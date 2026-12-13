package Y0;

import C0.C0014g;
import C0.C0015h;
import C0.C0019l;
import C0.C0030x;
import C0.O;
import C0.u0;
import C0.v0;
import C0.y0;
import O6.G;
import S0.J;
import S0.j0;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import v0.AbstractC1341D;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1364g;
import v0.C1371n;
import v0.C1372o;
import v0.Z;
import v0.a0;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;
import y0.C1522q;
import y0.C1523r;
import y0.RunnableC1512g;

/* loaded from: classes.dex */
public final class l extends L0.s {

    /* renamed from: I1, reason: collision with root package name */
    public static final int[] f7692I1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: J1, reason: collision with root package name */
    public static boolean f7693J1;

    /* renamed from: K1, reason: collision with root package name */
    public static boolean f7694K1;

    /* renamed from: A1, reason: collision with root package name */
    public boolean f7695A1;

    /* renamed from: B1, reason: collision with root package name */
    public int f7696B1;

    /* renamed from: C1, reason: collision with root package name */
    public k f7697C1;

    /* renamed from: D1, reason: collision with root package name */
    public t f7698D1;

    /* renamed from: E1, reason: collision with root package name */
    public long f7699E1;

    /* renamed from: F1, reason: collision with root package name */
    public long f7700F1;

    /* renamed from: G1, reason: collision with root package name */
    public boolean f7701G1;

    /* renamed from: H1, reason: collision with root package name */
    public int f7702H1;

    /* renamed from: S0, reason: collision with root package name */
    public final Context f7703S0;

    /* renamed from: T0, reason: collision with root package name */
    public final boolean f7704T0;

    /* renamed from: U0, reason: collision with root package name */
    public final E0.h f7705U0;

    /* renamed from: V0, reason: collision with root package name */
    public final int f7706V0;

    /* renamed from: W0, reason: collision with root package name */
    public final boolean f7707W0;

    /* renamed from: X0, reason: collision with root package name */
    public final u f7708X0;

    /* renamed from: Y0, reason: collision with root package name */
    public final G f7709Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public final long f7710Z0;

    /* renamed from: a1, reason: collision with root package name */
    public final PriorityQueue f7711a1;

    /* renamed from: b1, reason: collision with root package name */
    public j f7712b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f7713c1;
    public boolean d1;

    /* renamed from: e1, reason: collision with root package name */
    public E f7714e1;

    /* renamed from: f1, reason: collision with root package name */
    public boolean f7715f1;

    /* renamed from: g1, reason: collision with root package name */
    public int f7716g1;
    public List h1;

    /* renamed from: i1, reason: collision with root package name */
    public Surface f7717i1;

    /* renamed from: j1, reason: collision with root package name */
    public n f7718j1;

    /* renamed from: k1, reason: collision with root package name */
    public C1522q f7719k1;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f7720l1;

    /* renamed from: m1, reason: collision with root package name */
    public int f7721m1;

    /* renamed from: n1, reason: collision with root package name */
    public int f7722n1;

    /* renamed from: o1, reason: collision with root package name */
    public long f7723o1;

    /* renamed from: p1, reason: collision with root package name */
    public int f7724p1;

    /* renamed from: q1, reason: collision with root package name */
    public int f7725q1;

    /* renamed from: r1, reason: collision with root package name */
    public int f7726r1;

    /* renamed from: s1, reason: collision with root package name */
    public y0 f7727s1;

    /* renamed from: t1, reason: collision with root package name */
    public boolean f7728t1;

    /* renamed from: u1, reason: collision with root package name */
    public long f7729u1;

    /* renamed from: v1, reason: collision with root package name */
    public int f7730v1;
    public long w1;

    /* renamed from: x1, reason: collision with root package name */
    public a0 f7731x1;

    /* renamed from: y1, reason: collision with root package name */
    public a0 f7732y1;

    /* renamed from: z1, reason: collision with root package name */
    public int f7733z1;

    public l(i iVar) {
        super(2, iVar.f7682c, 30.0f);
        Context applicationContext = iVar.f7680a.getApplicationContext();
        this.f7703S0 = applicationContext;
        this.f7706V0 = iVar.f7686g;
        this.f7714e1 = null;
        this.f7705U0 = new E0.h(iVar.f7684e, iVar.f7685f, 1);
        this.f7704T0 = this.f7714e1 == null;
        this.f7708X0 = new u(applicationContext, this, iVar.f7683d);
        this.f7709Y0 = new G();
        this.f7707W0 = "NVIDIA".equals(Build.MANUFACTURER);
        this.f7719k1 = C1522q.f17720c;
        this.f7721m1 = 1;
        this.f7722n1 = 0;
        this.f7731x1 = a0.f16865d;
        this.f7696B1 = 0;
        this.f7732y1 = null;
        this.f7733z1 = -1000;
        this.f7699E1 = -9223372036854775807L;
        this.f7700F1 = -9223372036854775807L;
        this.f7711a1 = new PriorityQueue();
        this.f7710Z0 = -9223372036854775807L;
        this.f7727s1 = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x074f, code lost:
    
        if (r14.equals("A10-70L") == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x08b7, code lost:
    
        if (r1.equals("JSN-L21") == false) goto L662;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean M0(String str) {
        char c3;
        boolean z8;
        char c9 = 26;
        boolean z9 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (l.class) {
            try {
                if (!f7693J1) {
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 <= 28) {
                        String str2 = Build.DEVICE;
                        str2.getClass();
                        switch (str2.hashCode()) {
                            case -1339091551:
                                if (str2.equals("dangal")) {
                                    z8 = false;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case -1220081023:
                                if (str2.equals("dangalFHD")) {
                                    z8 = true;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case -1220066608:
                                if (str2.equals("dangalUHD")) {
                                    z8 = 2;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case -1012436106:
                                if (str2.equals("oneday")) {
                                    z8 = 3;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case -760312546:
                                if (str2.equals("aquaman")) {
                                    z8 = 4;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case -64886864:
                                if (str2.equals("magnolia")) {
                                    z8 = 5;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case 3415681:
                                if (str2.equals("once")) {
                                    z8 = 6;
                                    break;
                                }
                                z8 = -1;
                                break;
                            case 825323514:
                                if (str2.equals("machuca")) {
                                    z8 = 7;
                                    break;
                                }
                                z8 = -1;
                                break;
                            default:
                                z8 = -1;
                                break;
                        }
                        switch (z8) {
                            case false:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                            case true:
                                z9 = true;
                                break;
                        }
                        f7694K1 = z9;
                        f7693J1 = true;
                    }
                    if (i9 > 27 || !"HWEML".equals(Build.DEVICE)) {
                        String str3 = Build.MODEL;
                        str3.getClass();
                        switch (str3.hashCode()) {
                            case -349662828:
                                if (str3.equals("AFTJMST12")) {
                                    c3 = 0;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -321033677:
                                if (str3.equals("AFTKMST12")) {
                                    c3 = 1;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2006354:
                                if (str3.equals("AFTA")) {
                                    c3 = 2;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2006367:
                                if (str3.equals("AFTN")) {
                                    c3 = 3;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2006371:
                                if (str3.equals("AFTR")) {
                                    c3 = 4;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1785421873:
                                if (str3.equals("AFTEU011")) {
                                    c3 = 5;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1785421876:
                                if (str3.equals("AFTEU014")) {
                                    c3 = 6;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1798172390:
                                if (str3.equals("AFTSO001")) {
                                    c3 = 7;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2119412532:
                                if (str3.equals("AFTEUFF014")) {
                                    c3 = '\b';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            default:
                                c3 = 65535;
                                break;
                        }
                        switch (c3) {
                            default:
                                if (i9 <= 26) {
                                    String str4 = Build.DEVICE;
                                    str4.getClass();
                                    switch (str4.hashCode()) {
                                        case -2144781245:
                                            if (str4.equals("GIONEE_SWW1609")) {
                                                c9 = 0;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2144781185:
                                            if (str4.equals("GIONEE_SWW1627")) {
                                                c9 = 1;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2144781160:
                                            if (str4.equals("GIONEE_SWW1631")) {
                                                c9 = 2;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2097309513:
                                            if (str4.equals("K50a40")) {
                                                c9 = 3;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -2022874474:
                                            if (str4.equals("CP8676_I02")) {
                                                c9 = 4;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1978993182:
                                            if (str4.equals("NX541J")) {
                                                c9 = 5;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1978990237:
                                            if (str4.equals("NX573J")) {
                                                c9 = 6;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1936688988:
                                            if (str4.equals("PGN528")) {
                                                c9 = 7;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1936688066:
                                            if (str4.equals("PGN610")) {
                                                c9 = '\b';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1936688065:
                                            if (str4.equals("PGN611")) {
                                                c9 = '\t';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1931988508:
                                            if (str4.equals("AquaPowerM")) {
                                                c9 = '\n';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1885099851:
                                            if (str4.equals("RAIJIN")) {
                                                c9 = 11;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1696512866:
                                            if (str4.equals("XT1663")) {
                                                c9 = '\f';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1680025915:
                                            if (str4.equals("ComioS1")) {
                                                c9 = '\r';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1615810839:
                                            if (str4.equals("Phantom6")) {
                                                c9 = 14;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1600724499:
                                            if (str4.equals("pacificrim")) {
                                                c9 = 15;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1554255044:
                                            if (str4.equals("vernee_M5")) {
                                                c9 = 16;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1481772737:
                                            if (str4.equals("panell_dl")) {
                                                c9 = 17;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1481772730:
                                            if (str4.equals("panell_ds")) {
                                                c9 = 18;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1481772729:
                                            if (str4.equals("panell_dt")) {
                                                c9 = 19;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1320080169:
                                            if (str4.equals("GiONEE_GBL7319")) {
                                                c9 = 20;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1217592143:
                                            if (str4.equals("BRAVIA_ATV2")) {
                                                c9 = 21;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1180384755:
                                            if (str4.equals("iris60")) {
                                                c9 = 22;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1139198265:
                                            if (str4.equals("Slate_Pro")) {
                                                c9 = 23;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1052835013:
                                            if (str4.equals("namath")) {
                                                c9 = 24;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -993250464:
                                            if (str4.equals("A10-70F")) {
                                                c9 = 25;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -993250458:
                                            break;
                                        case -965403638:
                                            if (str4.equals("s905x018")) {
                                                c9 = 27;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -958336948:
                                            if (str4.equals("ELUGA_Ray_X")) {
                                                c9 = 28;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -879245230:
                                            if (str4.equals("tcl_eu")) {
                                                c9 = 29;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -842500323:
                                            if (str4.equals("nicklaus_f")) {
                                                c9 = 30;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -821392978:
                                            if (str4.equals("A7000-a")) {
                                                c9 = 31;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -797483286:
                                            if (str4.equals("SVP-DTV15")) {
                                                c9 = ' ';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -794946968:
                                            if (str4.equals("watson")) {
                                                c9 = '!';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -788334647:
                                            if (str4.equals("whyred")) {
                                                c9 = '\"';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -782144577:
                                            if (str4.equals("OnePlus5T")) {
                                                c9 = '#';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -575125681:
                                            if (str4.equals("GiONEE_CBL7513")) {
                                                c9 = '$';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -521118391:
                                            if (str4.equals("GIONEE_GBL7360")) {
                                                c9 = '%';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -430914369:
                                            if (str4.equals("Pixi4-7_3G")) {
                                                c9 = '&';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -290434366:
                                            if (str4.equals("taido_row")) {
                                                c9 = '\'';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -282781963:
                                            if (str4.equals("BLACK-1X")) {
                                                c9 = '(';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -277133239:
                                            if (str4.equals("Z12_PRO")) {
                                                c9 = ')';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -173639913:
                                            if (str4.equals("ELUGA_A3_Pro")) {
                                                c9 = '*';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -56598463:
                                            if (str4.equals("woods_fn")) {
                                                c9 = '+';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2126:
                                            if (str4.equals("C1")) {
                                                c9 = ',';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2564:
                                            if (str4.equals("Q5")) {
                                                c9 = '-';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2715:
                                            if (str4.equals("V1")) {
                                                c9 = '.';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2719:
                                            if (str4.equals("V5")) {
                                                c9 = '/';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3091:
                                            if (str4.equals("b5")) {
                                                c9 = '0';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3483:
                                            if (str4.equals("mh")) {
                                                c9 = '1';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 73405:
                                            if (str4.equals("JGZ")) {
                                                c9 = '2';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 75537:
                                            if (str4.equals("M04")) {
                                                c9 = '3';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 75739:
                                            if (str4.equals("M5c")) {
                                                c9 = '4';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76779:
                                            if (str4.equals("MX6")) {
                                                c9 = '5';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 78669:
                                            if (str4.equals("P85")) {
                                                c9 = '6';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 79305:
                                            if (str4.equals("PLE")) {
                                                c9 = '7';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 80618:
                                            if (str4.equals("QX1")) {
                                                c9 = '8';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 88274:
                                            if (str4.equals("Z80")) {
                                                c9 = '9';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 98846:
                                            if (str4.equals("cv1")) {
                                                c9 = ':';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 98848:
                                            if (str4.equals("cv3")) {
                                                c9 = ';';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 99329:
                                            if (str4.equals("deb")) {
                                                c9 = '<';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 101481:
                                            if (str4.equals("flo")) {
                                                c9 = '=';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1513190:
                                            if (str4.equals("1601")) {
                                                c9 = '>';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1514184:
                                            if (str4.equals("1713")) {
                                                c9 = '?';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1514185:
                                            if (str4.equals("1714")) {
                                                c9 = '@';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133089:
                                            if (str4.equals("F01H")) {
                                                c9 = 'A';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133091:
                                            if (str4.equals("F01J")) {
                                                c9 = 'B';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133120:
                                            if (str4.equals("F02H")) {
                                                c9 = 'C';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133151:
                                            if (str4.equals("F03H")) {
                                                c9 = 'D';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133182:
                                            if (str4.equals("F04H")) {
                                                c9 = 'E';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2133184:
                                            if (str4.equals("F04J")) {
                                                c9 = 'F';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2436959:
                                            if (str4.equals("P681")) {
                                                c9 = 'G';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2463773:
                                            if (str4.equals("Q350")) {
                                                c9 = 'H';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2464648:
                                            if (str4.equals("Q427")) {
                                                c9 = 'I';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2689555:
                                            if (str4.equals("XE2X")) {
                                                c9 = 'J';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3154429:
                                            if (str4.equals("fugu")) {
                                                c9 = 'K';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3284551:
                                            if (str4.equals("kate")) {
                                                c9 = 'L';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3351335:
                                            if (str4.equals("mido")) {
                                                c9 = 'M';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 3386211:
                                            if (str4.equals("p212")) {
                                                c9 = 'N';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 41325051:
                                            if (str4.equals("MEIZU_M5")) {
                                                c9 = 'O';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 51349633:
                                            if (str4.equals("601LV")) {
                                                c9 = 'P';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 51350594:
                                            if (str4.equals("602LV")) {
                                                c9 = 'Q';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 55178625:
                                            if (str4.equals("Aura_Note_2")) {
                                                c9 = 'R';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 61542055:
                                            if (str4.equals("A1601")) {
                                                c9 = 'S';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 65355429:
                                            if (str4.equals("E5643")) {
                                                c9 = 'T';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66214468:
                                            if (str4.equals("F3111")) {
                                                c9 = 'U';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66214470:
                                            if (str4.equals("F3113")) {
                                                c9 = 'V';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66214473:
                                            if (str4.equals("F3116")) {
                                                c9 = 'W';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66215429:
                                            if (str4.equals("F3211")) {
                                                c9 = 'X';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66215431:
                                            if (str4.equals("F3213")) {
                                                c9 = 'Y';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66215433:
                                            if (str4.equals("F3215")) {
                                                c9 = 'Z';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 66216390:
                                            if (str4.equals("F3311")) {
                                                c9 = '[';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76402249:
                                            if (str4.equals("PRO7S")) {
                                                c9 = '\\';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76404105:
                                            if (str4.equals("Q4260")) {
                                                c9 = ']';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 76404911:
                                            if (str4.equals("Q4310")) {
                                                c9 = '^';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 80963634:
                                            if (str4.equals("V23GB")) {
                                                c9 = '_';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 82882791:
                                            if (str4.equals("X3_HK")) {
                                                c9 = '`';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 98715550:
                                            if (str4.equals("i9031")) {
                                                c9 = 'a';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 101370885:
                                            if (str4.equals("l5460")) {
                                                c9 = 'b';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 102844228:
                                            if (str4.equals("le_x6")) {
                                                c9 = 'c';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 165221241:
                                            if (str4.equals("A2016a40")) {
                                                c9 = 'd';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 182191441:
                                            if (str4.equals("CPY83_I00")) {
                                                c9 = 'e';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 245388979:
                                            if (str4.equals("marino_f")) {
                                                c9 = 'f';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 287431619:
                                            if (str4.equals("griffin")) {
                                                c9 = 'g';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 307593612:
                                            if (str4.equals("A7010a48")) {
                                                c9 = 'h';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 308517133:
                                            if (str4.equals("A7020a48")) {
                                                c9 = 'i';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316215098:
                                            if (str4.equals("TB3-730F")) {
                                                c9 = 'j';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316215116:
                                            if (str4.equals("TB3-730X")) {
                                                c9 = 'k';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316246811:
                                            if (str4.equals("TB3-850F")) {
                                                c9 = 'l';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 316246818:
                                            if (str4.equals("TB3-850M")) {
                                                c9 = 'm';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 407160593:
                                            if (str4.equals("Pixi5-10_4G")) {
                                                c9 = 'n';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 507412548:
                                            if (str4.equals("QM16XE_U")) {
                                                c9 = 'o';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 793982701:
                                            if (str4.equals("GIONEE_WBL5708")) {
                                                c9 = 'p';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 794038622:
                                            if (str4.equals("GIONEE_WBL7365")) {
                                                c9 = 'q';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 794040393:
                                            if (str4.equals("GIONEE_WBL7519")) {
                                                c9 = 'r';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 835649806:
                                            if (str4.equals("manning")) {
                                                c9 = 's';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 917340916:
                                            if (str4.equals("A7000plus")) {
                                                c9 = 't';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 958008161:
                                            if (str4.equals("j2xlteins")) {
                                                c9 = 'u';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1060579533:
                                            if (str4.equals("panell_d")) {
                                                c9 = 'v';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1150207623:
                                            if (str4.equals("LS-5017")) {
                                                c9 = 'w';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1176899427:
                                            if (str4.equals("itel_S41")) {
                                                c9 = 'x';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1280332038:
                                            if (str4.equals("hwALE-H")) {
                                                c9 = 'y';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1306947716:
                                            if (str4.equals("EverStar_S")) {
                                                c9 = 'z';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1349174697:
                                            if (str4.equals("htc_e56ml_dtul")) {
                                                c9 = '{';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1522194893:
                                            if (str4.equals("woods_f")) {
                                                c9 = '|';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1691543273:
                                            if (str4.equals("CPH1609")) {
                                                c9 = '}';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1691544261:
                                            if (str4.equals("CPH1715")) {
                                                c9 = '~';
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1709443163:
                                            if (str4.equals("iball8735_9806")) {
                                                c9 = 127;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1865889110:
                                            if (str4.equals("santoni")) {
                                                c9 = 128;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1906253259:
                                            if (str4.equals("PB2-670M")) {
                                                c9 = 129;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 1977196784:
                                            if (str4.equals("Infinix-X572")) {
                                                c9 = 130;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2006372676:
                                            if (str4.equals("BRAVIA_ATV3_4K")) {
                                                c9 = 131;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2019281702:
                                            if (str4.equals("DM-01K")) {
                                                c9 = 132;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2029784656:
                                            if (str4.equals("HWBLN-H")) {
                                                c9 = 133;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2030379515:
                                            if (str4.equals("HWCAM-H")) {
                                                c9 = 134;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2033393791:
                                            if (str4.equals("ASUS_X00AD_2")) {
                                                c9 = 135;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2047190025:
                                            if (str4.equals("ELUGA_Note")) {
                                                c9 = 136;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2047252157:
                                            if (str4.equals("ELUGA_Prim")) {
                                                c9 = 137;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2048319463:
                                            if (str4.equals("HWVNS-H")) {
                                                c9 = 138;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case 2048855701:
                                            if (str4.equals("HWWAS-H")) {
                                                c9 = 139;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        default:
                                            c9 = 65535;
                                            break;
                                    }
                                    switch (c9) {
                                    }
                                }
                                break;
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case '\b':
                                break;
                        }
                        f7694K1 = z9;
                        f7693J1 = true;
                    }
                    z9 = true;
                    f7694K1 = z9;
                    f7693J1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f7694K1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007b, code lost:
    
        if (r10.equals("video/hevc") == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int N0(L0.o oVar, C1372o c1372o) {
        int i9;
        char c3 = 2;
        int i10 = c1372o.f16977u;
        if (i10 != -1 && (i9 = c1372o.f16978v) != -1) {
            String str = c1372o.f16970n;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                HashMap hashMap = L0.y.f4275a;
                Pair c9 = AbstractC1508c.c(c1372o);
                if (c9 != null) {
                    int intValue = ((Integer) c9.first).intValue();
                    if (intValue == 512 || intValue == 1 || intValue == 2) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = "video/hevc";
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (str.equals("video/3gpp")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -1662735862:
                    if (str.equals("video/av01")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -1662541442:
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i10 * i9) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i10 * i9) * 3) / 4);
                case 4:
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !oVar.f4191f)))) {
                        return ((AbstractC1527v.f(i9, 16) * AbstractC1527v.f(i10, 16)) * 768) / 4;
                    }
                    break;
                case 6:
                    return ((i10 * i9) * 3) / 8;
            }
        }
        return -1;
    }

    public static List O0(Context context, L0.j jVar, C1372o c1372o, boolean z8, boolean z9) {
        List d4;
        String str = c1372o.f16970n;
        if (str == null) {
            return i0.f17552e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !android.support.v4.media.session.b.l(context)) {
            String b9 = L0.y.b(c1372o);
            if (b9 == null) {
                d4 = i0.f17552e;
            } else {
                jVar.getClass();
                d4 = L0.y.d(b9, z8, z9);
            }
            if (!d4.isEmpty()) {
                return d4;
            }
        }
        return L0.y.f(jVar, c1372o, z8, z9);
    }

    public static int P0(L0.o oVar, C1372o c1372o) {
        if (c1372o.f16971o == -1) {
            return N0(oVar, c1372o);
        }
        List list = c1372o.f16973q;
        int size = list.size();
        int i9 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            i9 += ((byte[]) list.get(i10)).length;
        }
        return c1372o.f16971o + i9;
    }

    @Override // L0.s
    public final boolean D0(B0.g gVar) {
        boolean z8 = false;
        if (!S0(gVar)) {
            boolean z9 = gVar.f255t < this.f864y;
            if (z9 && !gVar.p(268435456)) {
                if (gVar.p(67108864)) {
                    gVar.A();
                    z8 = true;
                }
                if (z8) {
                    if (z9) {
                        this.f4221J0.f873d++;
                    } else {
                        this.f7711a1.add(Long.valueOf(gVar.f255t));
                        this.f7702H1++;
                    }
                }
                return z8;
            }
        }
        return false;
    }

    @Override // L0.s
    public final boolean E0() {
        C1372o c1372o = this.f4243Z;
        if (this.f7727s1 == null || this.f7728t1 || this.f7695A1) {
            return true;
        }
        return (c1372o != null && c1372o.f16972p > 0) || this.f4231O0 || this.f4210D0 != -9223372036854775807L;
    }

    @Override // L0.s
    public final boolean F0(L0.o oVar) {
        return R0(oVar);
    }

    @Override // L0.s, C0.t0
    public final void G(float f9, float f10) {
        super.G(f9, f10);
        E e9 = this.f7714e1;
        if (e9 != null) {
            e9.w(f9);
        } else {
            this.f7708X0.i(f9);
        }
    }

    @Override // L0.s
    public final boolean G0() {
        L0.o oVar = this.f4248f0;
        if (this.f7714e1 != null && oVar != null) {
            String str = oVar.f4186a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.G0();
    }

    @Override // L0.s, C0.AbstractC0013f
    public final void I() {
        E0.h hVar = this.f7705U0;
        this.f7732y1 = null;
        this.f7700F1 = -9223372036854775807L;
        U0();
        this.f7720l1 = false;
        this.f7697C1 = null;
        this.f7728t1 = true;
        try {
            super.I();
            C0014g c0014g = this.f4221J0;
            hVar.getClass();
            synchronized (c0014g) {
            }
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new A6.l(28, hVar, c0014g));
            }
            hVar.b(a0.f16865d);
        } catch (Throwable th) {
            C0014g c0014g2 = this.f4221J0;
            hVar.getClass();
            synchronized (c0014g2) {
                Handler handler2 = hVar.f1923a;
                if (handler2 != null) {
                    handler2.post(new A6.l(28, hVar, c0014g2));
                }
                hVar.b(a0.f16865d);
                throw th;
            }
        }
    }

    @Override // L0.s
    public final int I0(L0.j jVar, C1372o c1372o) {
        boolean z8;
        int i9 = 0;
        if (!AbstractC1341D.m(c1372o.f16970n)) {
            return u0.A(0, 0, 0, 0);
        }
        boolean z9 = c1372o.f16974r != null;
        Context context = this.f7703S0;
        List O02 = O0(context, jVar, c1372o, z9, false);
        if (z9 && O02.isEmpty()) {
            O02 = O0(context, jVar, c1372o, false, false);
        }
        if (O02.isEmpty()) {
            return u0.A(1, 0, 0, 0);
        }
        int i10 = c1372o.f16958O;
        if (i10 != 0 && i10 != 2) {
            return u0.A(2, 0, 0, 0);
        }
        L0.o oVar = (L0.o) O02.get(0);
        boolean e9 = oVar.e(c1372o);
        if (!e9) {
            for (int i11 = 1; i11 < O02.size(); i11++) {
                L0.o oVar2 = (L0.o) O02.get(i11);
                if (oVar2.e(c1372o)) {
                    e9 = true;
                    z8 = false;
                    oVar = oVar2;
                    break;
                }
            }
        }
        z8 = true;
        int i12 = e9 ? 4 : 3;
        int i13 = oVar.f(c1372o) ? 16 : 8;
        int i14 = oVar.f4192g ? 64 : 0;
        int i15 = z8 ? 128 : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(c1372o.f16970n) && !android.support.v4.media.session.b.l(context)) {
            i15 = 256;
        }
        if (e9) {
            List O03 = O0(context, jVar, c1372o, z9, true);
            if (!O03.isEmpty()) {
                HashMap hashMap = L0.y.f4275a;
                ArrayList arrayList = new ArrayList(O03);
                Collections.sort(arrayList, new L0.t(new C0030x(c1372o, 15)));
                L0.o oVar3 = (L0.o) arrayList.get(0);
                if (oVar3.e(c1372o) && oVar3.f(c1372o)) {
                    i9 = 32;
                }
            }
        }
        return i12 | i13 | i9 | i14 | i15;
    }

    @Override // C0.AbstractC0013f
    public final void J(boolean z8, boolean z9) {
        E e9;
        this.f4221J0 = new C0014g();
        v0 v0Var = this.f856d;
        v0Var.getClass();
        boolean z10 = v0Var.f1027b;
        AbstractC1506a.i((z10 && this.f7696B1 == 0) ? false : true);
        if (this.f7695A1 != z10) {
            this.f7695A1 = z10;
            w0();
        }
        C0014g c0014g = this.f4221J0;
        E0.h hVar = this.f7705U0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new A(hVar, c0014g, 5));
        }
        boolean z11 = this.f7715f1;
        u uVar = this.f7708X0;
        if (!z11) {
            if (this.h1 != null && this.f7714e1 == null) {
                C0019l c0019l = new C0019l(this.f7703S0, uVar);
                c0019l.f936a = true;
                C1523r c1523r = this.f859t;
                c1523r.getClass();
                c0019l.f941f = c1523r;
                AbstractC1506a.i(!c0019l.f937b);
                if (((q) c0019l.f940e) == null) {
                    c0019l.f940e = new q();
                }
                s sVar = new s(c0019l);
                c0019l.f937b = true;
                sVar.f7764o = 1;
                SparseArray sparseArray = sVar.f7754c;
                if (AbstractC1527v.k(sparseArray, 0)) {
                    e9 = (E) sparseArray.get(0);
                } else {
                    o oVar = new o(sVar, sVar.f7752a);
                    sVar.f7758g.add(oVar);
                    sparseArray.put(0, oVar);
                    e9 = oVar;
                }
                this.f7714e1 = e9;
            }
            this.f7715f1 = true;
        }
        E e10 = this.f7714e1;
        if (e10 == null) {
            C1523r c1523r2 = this.f859t;
            c1523r2.getClass();
            uVar.l = c1523r2;
            uVar.f(!z9 ? 1 : 0);
            return;
        }
        e10.h(new g(this));
        t tVar = this.f7698D1;
        if (tVar != null) {
            this.f7714e1.n(tVar);
        }
        if (this.f7717i1 != null && !this.f7719k1.equals(C1522q.f17720c)) {
            this.f7714e1.k(this.f7717i1, this.f7719k1);
        }
        this.f7714e1.v(this.f7722n1);
        this.f7714e1.w(this.f4240W);
        List list = this.h1;
        if (list != null) {
            this.f7714e1.f(list);
        }
        this.f7716g1 = !z9 ? 1 : 0;
        this.f4229N0 = true;
    }

    @Override // L0.s, C0.AbstractC0013f
    public final void K(long j9, boolean z8) {
        E e9 = this.f7714e1;
        if (e9 != null && !z8) {
            e9.e(true);
        }
        super.K(j9, z8);
        E e10 = this.f7714e1;
        u uVar = this.f7708X0;
        if (e10 == null) {
            y yVar = uVar.f7766b;
            yVar.m = 0L;
            yVar.f7802p = -1L;
            yVar.f7800n = -1L;
            uVar.f7772h = -9223372036854775807L;
            uVar.f7770f = -9223372036854775807L;
            uVar.f7769e = Math.min(uVar.f7769e, 1);
            uVar.f7773i = -9223372036854775807L;
        }
        if (z8) {
            E e11 = this.f7714e1;
            if (e11 != null) {
                e11.l(false);
            } else {
                uVar.c(false);
            }
        }
        U0();
        this.f7725q1 = 0;
    }

    @Override // C0.AbstractC0013f
    public final void L() {
        E e9 = this.f7714e1;
        if (e9 == null || !this.f7704T0) {
            return;
        }
        e9.release();
    }

    @Override // C0.AbstractC0013f
    public final void M() {
        try {
            try {
                this.f4261s0 = false;
                y0();
                w0();
                L5.c cVar = this.f4236S;
                if (cVar != null) {
                    cVar.U(null);
                }
                this.f4236S = null;
            } catch (Throwable th) {
                L5.c cVar2 = this.f4236S;
                if (cVar2 != null) {
                    cVar2.U(null);
                }
                this.f4236S = null;
                throw th;
            }
        } finally {
            this.f7715f1 = false;
            this.f7699E1 = -9223372036854775807L;
            n nVar = this.f7718j1;
            if (nVar != null) {
                nVar.release();
                this.f7718j1 = null;
            }
        }
    }

    @Override // C0.AbstractC0013f
    public final void N() {
        this.f7724p1 = 0;
        this.f859t.getClass();
        this.f7723o1 = SystemClock.elapsedRealtime();
        this.f7729u1 = 0L;
        this.f7730v1 = 0;
        E e9 = this.f7714e1;
        if (e9 != null) {
            e9.o();
        } else {
            this.f7708X0.d();
        }
    }

    @Override // C0.AbstractC0013f
    public final void O() {
        T0();
        int i9 = this.f7730v1;
        if (i9 != 0) {
            long j9 = this.f7729u1;
            E0.h hVar = this.f7705U0;
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new A(hVar, j9, i9));
            }
            this.f7729u1 = 0L;
            this.f7730v1 = 0;
        }
        E e9 = this.f7714e1;
        if (e9 != null) {
            e9.g();
        } else {
            this.f7708X0.e();
        }
    }

    @Override // L0.s, C0.AbstractC0013f
    public final void P(C1372o[] c1372oArr, long j9, long j10, J j11) {
        super.P(c1372oArr, j9, j10, j11);
        AbstractC1352O abstractC1352O = this.f850C;
        if (abstractC1352O.p()) {
            this.f7700F1 = -9223372036854775807L;
            return;
        }
        j11.getClass();
        this.f7700F1 = abstractC1352O.g(j11.f5898a, new C1350M()).f16783d;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface Q0(L0.o oVar) {
        boolean z8;
        m mVar;
        E e9 = this.f7714e1;
        if (e9 != null) {
            return e9.d();
        }
        Surface surface = this.f7717i1;
        if (surface != null) {
            return surface;
        }
        if (Build.VERSION.SDK_INT >= 35 && oVar.f4193h) {
            return null;
        }
        AbstractC1506a.i(Z0(oVar));
        n nVar = this.f7718j1;
        if (nVar != null && nVar.f7741a != oVar.f4191f && nVar != null) {
            nVar.release();
            this.f7718j1 = null;
        }
        if (this.f7718j1 == null) {
            Context context = this.f7703S0;
            boolean z9 = oVar.f4191f;
            boolean z10 = false;
            if (!z9) {
                int i9 = n.f7739d;
            } else if (!n.b(context)) {
                z8 = false;
                AbstractC1506a.i(z8);
                mVar = new m("ExoPlayer:PlaceholderSurface");
                int i10 = !z9 ? n.f7739d : 0;
                mVar.start();
                Handler handler = new Handler(mVar.getLooper(), mVar);
                mVar.f7735b = handler;
                mVar.f7734a = new RunnableC1512g(handler);
                synchronized (mVar) {
                    mVar.f7735b.obtainMessage(1, i10, 0).sendToTarget();
                    while (mVar.f7738e == null && mVar.f7737d == null && mVar.f7736c == null) {
                        try {
                            mVar.wait();
                        } catch (InterruptedException unused) {
                            z10 = true;
                        }
                    }
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                RuntimeException runtimeException = mVar.f7737d;
                if (runtimeException != null) {
                    throw runtimeException;
                }
                Error error = mVar.f7736c;
                if (error != null) {
                    throw error;
                }
                n nVar2 = mVar.f7738e;
                nVar2.getClass();
                this.f7718j1 = nVar2;
            }
            z8 = true;
            AbstractC1506a.i(z8);
            mVar = new m("ExoPlayer:PlaceholderSurface");
            if (!z9) {
            }
            mVar.start();
            Handler handler2 = new Handler(mVar.getLooper(), mVar);
            mVar.f7735b = handler2;
            mVar.f7734a = new RunnableC1512g(handler2);
            synchronized (mVar) {
            }
        }
        return this.f7718j1;
    }

    public final boolean R0(L0.o oVar) {
        if (this.f7714e1 != null) {
            return true;
        }
        Surface surface = this.f7717i1;
        if (surface == null || !surface.isValid()) {
            return (Build.VERSION.SDK_INT >= 35 && oVar.f4193h) || Z0(oVar);
        }
        return true;
    }

    @Override // L0.s
    public final C0015h S(L0.o oVar, C1372o c1372o, C1372o c1372o2) {
        C0015h b9 = oVar.b(c1372o, c1372o2);
        j jVar = this.f7712b1;
        jVar.getClass();
        int i9 = c1372o2.f16977u;
        int i10 = jVar.f7687a;
        int i11 = b9.f890e;
        if (i9 > i10 || c1372o2.f16978v > jVar.f7688b) {
            i11 |= 256;
        }
        if (P0(oVar, c1372o2) > jVar.f7689c) {
            i11 |= 64;
        }
        int i12 = i11;
        return new C0015h(oVar.f4186a, c1372o, c1372o2, i12 != 0 ? 0 : b9.f889d, i12);
    }

    public final boolean S0(B0.g gVar) {
        if (i() || gVar.p(536870912)) {
            return true;
        }
        long j9 = this.f7700F1;
        return j9 == -9223372036854775807L || j9 - (gVar.f255t - this.f4223K0.f4204c) <= PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH;
    }

    @Override // L0.s
    public final L0.n T(IllegalStateException illegalStateException, L0.o oVar) {
        Surface surface = this.f7717i1;
        f fVar = new f(illegalStateException, oVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return fVar;
    }

    public final void T0() {
        if (this.f7724p1 > 0) {
            this.f859t.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j9 = elapsedRealtime - this.f7723o1;
            int i9 = this.f7724p1;
            E0.h hVar = this.f7705U0;
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new A(hVar, i9, j9));
            }
            this.f7724p1 = 0;
            this.f7723o1 = elapsedRealtime;
        }
    }

    public final void U0() {
        if (this.f7695A1) {
            int i9 = Build.VERSION.SDK_INT;
            L0.l lVar = this.f4242Y;
            if (lVar == null) {
                return;
            }
            this.f7697C1 = new k(this, lVar);
            if (i9 >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                lVar.d(bundle);
            }
        }
    }

    public final void V0(long j9) {
        Surface surface;
        L0(j9);
        a0 a0Var = this.f7731x1;
        boolean equals = a0Var.equals(a0.f16865d);
        E0.h hVar = this.f7705U0;
        if (!equals && !a0Var.equals(this.f7732y1)) {
            this.f7732y1 = a0Var;
            hVar.b(a0Var);
        }
        this.f4221J0.f874e++;
        u uVar = this.f7708X0;
        boolean z8 = uVar.f7769e != 3;
        uVar.f7769e = 3;
        uVar.l.getClass();
        uVar.f7771g = AbstractC1527v.M(SystemClock.elapsedRealtime());
        if (z8 && (surface = this.f7717i1) != null) {
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new D2.a(hVar, surface, SystemClock.elapsedRealtime()));
            }
            this.f7720l1 = true;
        }
        q0(j9);
    }

    public final void W0(L0.l lVar, int i9, long j9) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        lVar.z(i9, j9);
        Trace.endSection();
        this.f4221J0.f874e++;
        this.f7725q1 = 0;
        if (this.f7714e1 == null) {
            a0 a0Var = this.f7731x1;
            boolean equals = a0Var.equals(a0.f16865d);
            E0.h hVar = this.f7705U0;
            if (!equals && !a0Var.equals(this.f7732y1)) {
                this.f7732y1 = a0Var;
                hVar.b(a0Var);
            }
            u uVar = this.f7708X0;
            boolean z8 = uVar.f7769e != 3;
            uVar.f7769e = 3;
            uVar.l.getClass();
            uVar.f7771g = AbstractC1527v.M(SystemClock.elapsedRealtime());
            if (!z8 || (surface = this.f7717i1) == null) {
                return;
            }
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new D2.a(hVar, surface, SystemClock.elapsedRealtime()));
            }
            this.f7720l1 = true;
        }
    }

    public final void X0(Object obj) {
        Handler handler;
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        Surface surface2 = this.f7717i1;
        E0.h hVar = this.f7705U0;
        if (surface2 == surface) {
            if (surface != null) {
                a0 a0Var = this.f7732y1;
                if (a0Var != null) {
                    hVar.b(a0Var);
                }
                Surface surface3 = this.f7717i1;
                if (surface3 == null || !this.f7720l1 || (handler = hVar.f1923a) == null) {
                    return;
                }
                handler.post(new D2.a(hVar, surface3, SystemClock.elapsedRealtime()));
                return;
            }
            return;
        }
        this.f7717i1 = surface;
        E e9 = this.f7714e1;
        u uVar = this.f7708X0;
        if (e9 == null) {
            uVar.h(surface);
        }
        this.f7720l1 = false;
        int i9 = this.f860u;
        L0.l lVar = this.f4242Y;
        if (lVar != null && this.f7714e1 == null) {
            L0.o oVar = this.f4248f0;
            oVar.getClass();
            boolean R02 = R0(oVar);
            int i10 = Build.VERSION.SDK_INT;
            if (!R02 || this.f7713c1) {
                w0();
                h0();
            } else {
                Surface Q02 = Q0(oVar);
                if (Q02 != null) {
                    lVar.s(Q02);
                } else {
                    if (i10 < 35) {
                        throw new IllegalStateException();
                    }
                    lVar.q();
                }
            }
        }
        if (surface != null) {
            a0 a0Var2 = this.f7732y1;
            if (a0Var2 != null) {
                hVar.b(a0Var2);
            }
        } else {
            this.f7732y1 = null;
            E e10 = this.f7714e1;
            if (e10 != null) {
                e10.a();
            }
        }
        if (i9 == 2) {
            E e11 = this.f7714e1;
            if (e11 != null) {
                e11.l(true);
            } else {
                uVar.c(true);
            }
        }
        U0();
    }

    public final boolean Y0(long j9, long j10, boolean z8, boolean z9) {
        if (this.f7714e1 != null && this.f7704T0) {
            j10 -= -this.f7699E1;
        }
        if (j9 < -500000 && !z8) {
            j0 j0Var = this.f861v;
            j0Var.getClass();
            int h9 = j0Var.h(j10 - this.f863x);
            if (h9 != 0) {
                PriorityQueue priorityQueue = this.f7711a1;
                if (z9) {
                    C0014g c0014g = this.f4221J0;
                    int i9 = c0014g.f873d + h9;
                    c0014g.f873d = i9;
                    c0014g.f875f += this.f7726r1;
                    c0014g.f873d = priorityQueue.size() + i9;
                } else {
                    this.f4221J0.f879j++;
                    b1(priorityQueue.size() + h9, this.f7726r1);
                }
                if (X()) {
                    h0();
                }
                E e9 = this.f7714e1;
                if (e9 != null) {
                    e9.e(false);
                }
                return true;
            }
        }
        return false;
    }

    @Override // L0.s
    public final int Z(B0.g gVar) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.f7727s1 == null && !this.f7695A1) || gVar.f255t >= this.f864y || S0(gVar)) ? 0 : 32;
        }
        return 0;
    }

    public final boolean Z0(L0.o oVar) {
        if (this.f7695A1 || M0(oVar.f4186a)) {
            return false;
        }
        return !oVar.f4191f || n.b(this.f7703S0);
    }

    @Override // L0.s
    public final float a0(float f9, C1372o c1372o, C1372o[] c1372oArr) {
        L0.o oVar;
        float f10 = -1.0f;
        for (C1372o c1372o2 : c1372oArr) {
            float f11 = c1372o2.f16981y;
            if (f11 != -1.0f) {
                f10 = Math.max(f10, f11);
            }
        }
        float f12 = f10 == -1.0f ? -1.0f : f10 * f9;
        if (this.f7727s1 == null || (oVar = this.f4248f0) == null) {
            return f12;
        }
        int i9 = c1372o.f16977u;
        float f13 = -3.4028235E38f;
        if (oVar.f4194i) {
            float f14 = oVar.l;
            int i10 = c1372o.f16978v;
            if (f14 != -3.4028235E38f && oVar.f4195j == i9 && oVar.f4196k == i10) {
                f13 = f14;
            } else {
                float f15 = 1024.0f;
                if (!oVar.g(i9, i10, 1024.0f)) {
                    f13 = 0.0f;
                    while (true) {
                        float f16 = f15 - f13;
                        if (Math.abs(f16) <= 5.0f) {
                            break;
                        }
                        float f17 = (f16 / 2.0f) + f13;
                        if (oVar.g(i9, i10, f17)) {
                            f13 = f17;
                        } else {
                            f15 = f17;
                        }
                    }
                } else {
                    f13 = 1024.0f;
                }
                oVar.l = f13;
                oVar.f4195j = i9;
                oVar.f4196k = i10;
            }
        }
        return f12 != -1.0f ? Math.max(f12, f13) : f13;
    }

    public final void a1(L0.l lVar, int i9) {
        Trace.beginSection("skipVideoBuffer");
        lVar.i(i9);
        Trace.endSection();
        this.f4221J0.f875f++;
    }

    @Override // C0.AbstractC0013f, C0.t0
    public final boolean b() {
        if (!this.f4213F0) {
            return false;
        }
        E e9 = this.f7714e1;
        return e9 == null || e9.b();
    }

    @Override // L0.s
    public final ArrayList b0(L0.j jVar, C1372o c1372o, boolean z8) {
        List O02 = O0(this.f7703S0, jVar, c1372o, z8, this.f7695A1);
        HashMap hashMap = L0.y.f4275a;
        ArrayList arrayList = new ArrayList(O02);
        Collections.sort(arrayList, new L0.t(new C0030x(c1372o, 15)));
        return arrayList;
    }

    public final void b1(int i9, int i10) {
        C0014g c0014g = this.f4221J0;
        c0014g.f877h += i9;
        int i11 = i9 + i10;
        c0014g.f876g += i11;
        this.f7724p1 += i11;
        int i12 = this.f7725q1 + i11;
        this.f7725q1 = i12;
        c0014g.f878i = Math.max(i12, c0014g.f878i);
        int i13 = this.f7706V0;
        if (i13 <= 0 || this.f7724p1 < i13) {
            return;
        }
        T0();
    }

    @Override // L0.s, C0.t0
    public final void c(long j9, long j10) {
        E e9 = this.f7714e1;
        if (e9 != null) {
            try {
                e9.c(j9, j10);
            } catch (D e10) {
                throw H(e10, e10.f7651a, false, 7001);
            }
        }
        super.c(j9, j10);
    }

    public final void c1(long j9) {
        C0014g c0014g = this.f4221J0;
        c0014g.f880k += j9;
        c0014g.l++;
        this.f7729u1 += j9;
        this.f7730v1++;
    }

    @Override // L0.s
    public final com.google.crypto.tink.internal.r d0(L0.o oVar, C1372o c1372o, MediaCrypto mediaCrypto, float f9) {
        boolean z8;
        C1364g c1364g;
        int i9;
        j jVar;
        Point point;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int i10;
        C1372o[] c1372oArr;
        int i11;
        char c3;
        boolean z9;
        int N02;
        String str = oVar.f4188c;
        C1372o[] c1372oArr2 = this.f862w;
        c1372oArr2.getClass();
        int i12 = c1372o.f16977u;
        int P02 = P0(oVar, c1372o);
        int length = c1372oArr2.length;
        float f10 = c1372o.f16981y;
        int i13 = c1372o.f16977u;
        C1364g c1364g2 = c1372o.f16947D;
        int i14 = c1372o.f16978v;
        if (length == 1) {
            if (P02 != -1 && (N02 = N0(oVar, c1372o)) != -1) {
                P02 = Math.min((int) (P02 * 1.5f), N02);
            }
            jVar = new j(i12, i14, P02);
            z8 = true;
            c1364g = c1364g2;
            i9 = i14;
        } else {
            int length2 = c1372oArr2.length;
            z8 = true;
            int i15 = i14;
            int i16 = 0;
            boolean z10 = false;
            while (i16 < length2) {
                C1372o c1372o2 = c1372oArr2[i16];
                int i17 = i16;
                if (c1364g2 != null && c1372o2.f16947D == null) {
                    C1371n a2 = c1372o2.a();
                    a2.f16908C = c1364g2;
                    c1372o2 = new C1372o(a2);
                }
                if (oVar.b(c1372o, c1372o2).f889d != 0) {
                    int i18 = c1372o2.f16978v;
                    c1372oArr = c1372oArr2;
                    int i19 = c1372o2.f16977u;
                    i11 = length2;
                    c3 = 65535;
                    z10 |= i19 == -1 || i18 == -1;
                    int max = Math.max(i12, i19);
                    i15 = Math.max(i15, i18);
                    P02 = Math.max(P02, P0(oVar, c1372o2));
                    i12 = max;
                } else {
                    c1372oArr = c1372oArr2;
                    i11 = length2;
                    c3 = 65535;
                }
                i16 = i17 + 1;
                c1372oArr2 = c1372oArr;
                length2 = i11;
            }
            if (z10) {
                AbstractC1506a.A("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i12 + "x" + i15);
                boolean z11 = i14 > i13;
                int i20 = z11 ? i14 : i13;
                boolean z12 = z11;
                int i21 = z11 ? i13 : i14;
                float f11 = i21 / i20;
                int[] iArr = f7692I1;
                c1364g = c1364g2;
                int i22 = 0;
                while (i22 < 9) {
                    int i23 = iArr[i22];
                    int i24 = i22;
                    int i25 = (int) (i23 * f11);
                    if (i23 <= i20 || i25 <= i21) {
                        break;
                    }
                    if (!z12) {
                        i25 = i23;
                    }
                    if (!z12) {
                        i23 = i25;
                    }
                    int i26 = i21;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = oVar.f4189d;
                    if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        i10 = i20;
                        point = null;
                    } else {
                        int widthAlignment = videoCapabilities.getWidthAlignment();
                        i10 = i20;
                        int heightAlignment = videoCapabilities.getHeightAlignment();
                        point = new Point(AbstractC1527v.f(i25, widthAlignment) * widthAlignment, AbstractC1527v.f(i23, heightAlignment) * heightAlignment);
                    }
                    if (point != null) {
                        i9 = i14;
                        if (oVar.g(point.x, point.y, f10)) {
                            break;
                        }
                    } else {
                        i9 = i14;
                    }
                    i22 = i24 + 1;
                    i14 = i9;
                    i21 = i26;
                    i20 = i10;
                }
                i9 = i14;
                point = null;
                if (point != null) {
                    i12 = Math.max(i12, point.x);
                    i15 = Math.max(i15, point.y);
                    C1371n a4 = c1372o.a();
                    a4.f16937t = i12;
                    a4.f16938u = i15;
                    P02 = Math.max(P02, N0(oVar, new C1372o(a4)));
                    AbstractC1506a.A("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i12 + "x" + i15);
                }
            } else {
                c1364g = c1364g2;
                i9 = i14;
            }
            jVar = new j(i12, i15, P02);
        }
        this.f7712b1 = jVar;
        int i27 = this.f7695A1 ? this.f7696B1 : 0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i13);
        mediaFormat.setInteger("height", i9);
        AbstractC1506a.z(mediaFormat, c1372o.f16973q);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f10);
        }
        AbstractC1506a.v(mediaFormat, "rotation-degrees", c1372o.f16982z);
        if (c1364g != null) {
            C1364g c1364g3 = c1364g;
            AbstractC1506a.v(mediaFormat, "color-transfer", c1364g3.f16887c);
            AbstractC1506a.v(mediaFormat, "color-standard", c1364g3.f16885a);
            AbstractC1506a.v(mediaFormat, "color-range", c1364g3.f16886b);
            byte[] bArr = c1364g3.f16888d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(c1372o.f16970n)) {
            HashMap hashMap = L0.y.f4275a;
            Pair c9 = AbstractC1508c.c(c1372o);
            if (c9 != null) {
                AbstractC1506a.v(mediaFormat, "profile", ((Integer) c9.first).intValue());
            }
        }
        mediaFormat.setInteger("max-width", jVar.f7687a);
        mediaFormat.setInteger("max-height", jVar.f7688b);
        AbstractC1506a.v(mediaFormat, "max-input-size", jVar.f7689c);
        int i28 = Build.VERSION.SDK_INT;
        mediaFormat.setInteger(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, 0);
        if (f9 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f9);
        }
        if (this.f7707W0) {
            z9 = z8;
            mediaFormat.setInteger("no-post-process", z9 ? 1 : 0);
            mediaFormat.setInteger("auto-frc", 0);
        } else {
            z9 = z8;
        }
        if (i27 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", z9);
            mediaFormat.setInteger("audio-session-id", i27);
        }
        if (i28 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f7733z1));
        }
        Surface Q02 = Q0(oVar);
        if (this.f7714e1 != null && !AbstractC1527v.H(this.f7703S0)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new com.google.crypto.tink.internal.r(oVar, mediaFormat, c1372o, Q02, mediaCrypto, null);
    }

    @Override // L0.s
    public final void e0(B0.g gVar) {
        if (this.d1) {
            ByteBuffer byteBuffer = gVar.f256u;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b9 = byteBuffer.get();
                short s5 = byteBuffer.getShort();
                short s9 = byteBuffer.getShort();
                byte b10 = byteBuffer.get();
                byte b11 = byteBuffer.get();
                byteBuffer.position(0);
                if (b9 == -75 && s5 == 60 && s9 == 1 && b10 == 4) {
                    if (b11 == 0 || b11 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        L0.l lVar = this.f4242Y;
                        lVar.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        lVar.d(bundle);
                    }
                }
            }
        }
    }

    @Override // L0.s, C0.t0
    public final boolean f() {
        boolean f9 = super.f();
        E e9 = this.f7714e1;
        if (e9 != null) {
            return e9.m(f9);
        }
        if (f9 && (this.f4242Y == null || this.f7695A1)) {
            return true;
        }
        return this.f7708X0.b(f9);
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // L0.s
    public final boolean j0(C1372o c1372o) {
        E e9 = this.f7714e1;
        if (e9 == null || e9.t()) {
            return true;
        }
        try {
            return this.f7714e1.j(c1372o);
        } catch (D e10) {
            throw H(e10, c1372o, false, 7000);
        }
    }

    @Override // L0.s
    public final void k0(Exception exc) {
        AbstractC1506a.n("MediaCodecVideoRenderer", "Video codec error", exc);
        E0.h hVar = this.f7705U0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new A(hVar, exc, 1));
        }
    }

    @Override // L0.s
    public final void l0(long j9, long j10, String str) {
        String str2;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        E0.h hVar = this.f7705U0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            str2 = str;
            handler.post(new A(hVar, str2, j9, j10));
        } else {
            str2 = str;
        }
        this.f7713c1 = M0(str2);
        L0.o oVar = this.f4248f0;
        oVar.getClass();
        boolean z8 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(oVar.f4187b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = oVar.f4189d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            int length = codecProfileLevelArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                if (codecProfileLevelArr[i9].profile == 16384) {
                    z8 = true;
                    break;
                }
                i9++;
            }
        }
        this.d1 = z8;
        U0();
    }

    @Override // L0.s
    public final void m0(String str) {
        E0.h hVar = this.f7705U0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new A(hVar, str, 2));
        }
    }

    @Override // L0.s
    public final C0015h n0(A0.l lVar) {
        C0015h n02 = super.n0(lVar);
        C1372o c1372o = (C1372o) lVar.f51c;
        c1372o.getClass();
        E0.h hVar = this.f7705U0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new A6.l(hVar, c1372o, n02, 27));
        }
        return n02;
    }

    @Override // L0.s
    public final void o0(C1372o c1372o, MediaFormat mediaFormat) {
        int integer;
        int i9;
        L0.l lVar = this.f4242Y;
        if (lVar != null) {
            lVar.k(this.f7721m1);
        }
        if (this.f7695A1) {
            i9 = c1372o.f16977u;
            integer = c1372o.f16978v;
        } else {
            mediaFormat.getClass();
            boolean z8 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z8 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z8 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i9 = integer2;
        }
        float f9 = c1372o.f16944A;
        int i10 = c1372o.f16982z;
        if (i10 == 90 || i10 == 270) {
            f9 = 1.0f / f9;
            int i11 = integer;
            integer = i9;
            i9 = i11;
        }
        this.f7731x1 = new a0(f9, i9, integer);
        E e9 = this.f7714e1;
        if (e9 == null || !this.f7701G1) {
            this.f7708X0.g(c1372o.f16981y);
        } else {
            C1371n a2 = c1372o.a();
            a2.f16937t = i9;
            a2.f16938u = integer;
            a2.f16943z = f9;
            C1372o c1372o2 = new C1372o(a2);
            int i12 = this.f7716g1;
            List list = this.h1;
            if (list == null) {
                C1448I c1448i = AbstractC1451L.f17499b;
                list = i0.f17552e;
            }
            e9.q(c1372o2, this.f4223K0.f4203b, i12, list);
            this.f7716g1 = 2;
        }
        this.f7701G1 = false;
    }

    @Override // C0.AbstractC0013f, C0.p0
    public final void q(int i9, Object obj) {
        if (i9 == 1) {
            X0(obj);
            return;
        }
        if (i9 == 7) {
            obj.getClass();
            t tVar = (t) obj;
            this.f7698D1 = tVar;
            E e9 = this.f7714e1;
            if (e9 != null) {
                e9.n(tVar);
                return;
            }
            return;
        }
        if (i9 == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.f7696B1 != intValue) {
                this.f7696B1 = intValue;
                if (this.f7695A1) {
                    w0();
                    return;
                }
                return;
            }
            return;
        }
        if (i9 == 4) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.f7721m1 = intValue2;
            L0.l lVar = this.f4242Y;
            if (lVar != null) {
                lVar.k(intValue2);
                return;
            }
            return;
        }
        if (i9 == 5) {
            obj.getClass();
            int intValue3 = ((Integer) obj).intValue();
            this.f7722n1 = intValue3;
            E e10 = this.f7714e1;
            if (e10 != null) {
                e10.v(intValue3);
                return;
            }
            y yVar = this.f7708X0.f7766b;
            if (yVar.f7798j == intValue3) {
                return;
            }
            yVar.f7798j = intValue3;
            yVar.d(true);
            return;
        }
        if (i9 == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(Z.f16857a)) {
                E e11 = this.f7714e1;
                if (e11 == null || !e11.t()) {
                    return;
                }
                this.f7714e1.p();
                return;
            }
            this.h1 = list;
            E e12 = this.f7714e1;
            if (e12 != null) {
                e12.f(list);
                return;
            }
            return;
        }
        if (i9 == 14) {
            obj.getClass();
            C1522q c1522q = (C1522q) obj;
            if (c1522q.f17721a == 0 || c1522q.f17722b == 0) {
                return;
            }
            this.f7719k1 = c1522q;
            E e13 = this.f7714e1;
            if (e13 != null) {
                Surface surface = this.f7717i1;
                AbstractC1506a.j(surface);
                e13.k(surface, c1522q);
                return;
            }
            return;
        }
        switch (i9) {
            case 16:
                obj.getClass();
                this.f7733z1 = ((Integer) obj).intValue();
                L0.l lVar2 = this.f4242Y;
                if (lVar2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f7733z1));
                    lVar2.d(bundle);
                    break;
                }
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                Surface surface2 = this.f7717i1;
                X0(null);
                obj.getClass();
                ((l) obj).q(1, surface2);
                break;
            case 18:
                boolean z8 = this.f7727s1 != null;
                y0 y0Var = (y0) obj;
                this.f7727s1 = y0Var;
                if (z8 != (y0Var != null)) {
                    J0(this.f4243Z);
                    break;
                }
                break;
            default:
                if (i9 == 11) {
                    O o8 = (O) obj;
                    o8.getClass();
                    this.f4237T = o8;
                    break;
                }
                break;
        }
    }

    @Override // L0.s
    public final void q0(long j9) {
        super.q0(j9);
        if (this.f7695A1) {
            return;
        }
        this.f7726r1--;
    }

    @Override // L0.s
    public final void r0() {
        E e9 = this.f7714e1;
        if (e9 != null) {
            e9.s();
            if (this.f7699E1 == -9223372036854775807L) {
                this.f7699E1 = this.f4223K0.f4203b;
            }
            this.f7714e1.r(-this.f7699E1);
        } else {
            this.f7708X0.f(2);
        }
        this.f7701G1 = true;
        U0();
    }

    @Override // C0.t0
    public final void s() {
        E e9 = this.f7714e1;
        if (e9 == null) {
            u uVar = this.f7708X0;
            if (uVar.f7769e == 0) {
                uVar.f7769e = 1;
                return;
            }
            return;
        }
        int i9 = this.f7716g1;
        if (i9 == 0 || i9 == 1) {
            this.f7716g1 = 0;
        } else {
            e9.u();
        }
    }

    @Override // L0.s
    public final void s0(B0.g gVar) {
        this.f7702H1 = 0;
        int Z8 = Z(gVar);
        if ((Build.VERSION.SDK_INT < 34 || (Z8 & 32) == 0) && !this.f7695A1) {
            this.f7726r1++;
        }
    }

    @Override // L0.s
    public final boolean u0(long j9, long j10, L0.l lVar, ByteBuffer byteBuffer, int i9, int i10, int i11, long j11, boolean z8, boolean z9, C1372o c1372o) {
        int i12;
        lVar.getClass();
        long j12 = j11 - this.f4223K0.f4204c;
        int i13 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f7711a1;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j11) {
                break;
            }
            i13++;
            priorityQueue.poll();
        }
        b1(i13, 0);
        E e9 = this.f7714e1;
        if (e9 != null) {
            if (!z8 || z9) {
                return e9.i(j11, new h(this, lVar, i9, j12));
            }
            a1(lVar, i9);
            return true;
        }
        int a2 = this.f7708X0.a(j11, j9, j10, this.f4223K0.f4203b, z8, z9, this.f7709Y0);
        G g2 = this.f7709Y0;
        if (a2 == 0) {
            this.f859t.getClass();
            long nanoTime = System.nanoTime();
            t tVar = this.f7698D1;
            if (tVar != null) {
                tVar.e(j12, nanoTime, c1372o, this.f4244a0);
            }
            W0(lVar, i9, nanoTime);
            c1(g2.f5050a);
            return true;
        }
        if (a2 == 1) {
            long j13 = g2.f5051b;
            long j14 = g2.f5050a;
            if (j13 == this.w1) {
                a1(lVar, i9);
            } else {
                t tVar2 = this.f7698D1;
                if (tVar2 != null) {
                    i12 = i9;
                    tVar2.e(j12, j13, c1372o, this.f4244a0);
                } else {
                    i12 = i9;
                }
                W0(lVar, i12, j13);
            }
            c1(j14);
            this.w1 = j13;
            return true;
        }
        if (a2 == 2) {
            Trace.beginSection("dropVideoBuffer");
            lVar.i(i9);
            Trace.endSection();
            b1(0, 1);
            c1(g2.f5050a);
            return true;
        }
        if (a2 == 3) {
            a1(lVar, i9);
            c1(g2.f5050a);
            return true;
        }
        if (a2 == 4 || a2 == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(a2));
    }

    @Override // L0.s
    public final void x0() {
        E e9 = this.f7714e1;
        if (e9 != null) {
            e9.s();
        }
    }

    @Override // L0.s
    public final void z0() {
        super.z0();
        this.f7711a1.clear();
        this.f7726r1 = 0;
        this.f7702H1 = 0;
        this.f7728t1 = false;
    }
}
