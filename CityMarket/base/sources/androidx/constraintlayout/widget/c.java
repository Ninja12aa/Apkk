package androidx.constraintlayout.widget;

import B.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.datastore.preferences.protobuf.C1443e;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import io.flutter.Build;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ConstraintSet.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f14398d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f14399e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, ConstraintAttribute> f14400a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14401b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Integer, a> f14402c = new HashMap<>();

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f14404b = new d();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0185c f14405c = new C0185c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f14406d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f14407e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, ConstraintAttribute> f14408f = new HashMap<>();

        public final void a(ConstraintLayout.b bVar) {
            b bVar2 = this.f14406d;
            bVar.f14349d = bVar2.f14448g;
            bVar.f14351e = bVar2.f14450h;
            bVar.f14353f = bVar2.f14452i;
            bVar.f14355g = bVar2.f14454j;
            bVar.f14357h = bVar2.f14455k;
            bVar.f14359i = bVar2.f14456l;
            bVar.f14361j = bVar2.f14457m;
            bVar.f14363k = bVar2.f14458n;
            bVar.f14365l = bVar2.f14459o;
            bVar.f14370p = bVar2.f14460p;
            bVar.f14371q = bVar2.f14461q;
            bVar.f14372r = bVar2.f14462r;
            bVar.f14373s = bVar2.f14463s;
            ((ViewGroup.MarginLayoutParams) bVar).leftMargin = bVar2.f14412C;
            ((ViewGroup.MarginLayoutParams) bVar).rightMargin = bVar2.f14413D;
            ((ViewGroup.MarginLayoutParams) bVar).topMargin = bVar2.f14414E;
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = bVar2.f14415F;
            bVar.f14378x = bVar2.f14423N;
            bVar.f14379y = bVar2.f14422M;
            bVar.f14375u = bVar2.f14419J;
            bVar.f14377w = bVar2.f14421L;
            bVar.f14380z = bVar2.f14464t;
            bVar.f14317A = bVar2.f14465u;
            bVar.f14367m = bVar2.f14467w;
            bVar.f14368n = bVar2.f14468x;
            bVar.f14369o = bVar2.f14469y;
            bVar.f14318B = bVar2.f14466v;
            bVar.f14332P = bVar2.f14470z;
            bVar.f14333Q = bVar2.f14410A;
            bVar.f14321E = bVar2.f14424O;
            bVar.f14320D = bVar2.f14425P;
            bVar.f14323G = bVar2.f14427R;
            bVar.f14322F = bVar2.f14426Q;
            bVar.f14335S = bVar2.f14449g0;
            bVar.f14336T = bVar2.f14451h0;
            bVar.f14324H = bVar2.f14428S;
            bVar.f14325I = bVar2.f14429T;
            bVar.f14328L = bVar2.f14430U;
            bVar.f14329M = bVar2.f14431V;
            bVar.f14326J = bVar2.f14432W;
            bVar.f14327K = bVar2.f14433X;
            bVar.f14330N = bVar2.f14434Y;
            bVar.f14331O = bVar2.f14435Z;
            bVar.f14334R = bVar2.f14411B;
            bVar.f14347c = bVar2.f14446f;
            bVar.f14343a = bVar2.f14442d;
            bVar.f14345b = bVar2.f14444e;
            ((ViewGroup.MarginLayoutParams) bVar).width = bVar2.f14438b;
            ((ViewGroup.MarginLayoutParams) bVar).height = bVar2.f14440c;
            String str = bVar2.f14447f0;
            if (str != null) {
                bVar.f14337U = str;
            }
            bVar.setMarginStart(bVar2.f14417H);
            bVar.setMarginEnd(bVar2.f14416G);
            bVar.a();
        }

        public final void b(int i10, ConstraintLayout.b bVar) {
            this.f14403a = i10;
            int i11 = bVar.f14349d;
            b bVar2 = this.f14406d;
            bVar2.f14448g = i11;
            bVar2.f14450h = bVar.f14351e;
            bVar2.f14452i = bVar.f14353f;
            bVar2.f14454j = bVar.f14355g;
            bVar2.f14455k = bVar.f14357h;
            bVar2.f14456l = bVar.f14359i;
            bVar2.f14457m = bVar.f14361j;
            bVar2.f14458n = bVar.f14363k;
            bVar2.f14459o = bVar.f14365l;
            bVar2.f14460p = bVar.f14370p;
            bVar2.f14461q = bVar.f14371q;
            bVar2.f14462r = bVar.f14372r;
            bVar2.f14463s = bVar.f14373s;
            bVar2.f14464t = bVar.f14380z;
            bVar2.f14465u = bVar.f14317A;
            bVar2.f14466v = bVar.f14318B;
            bVar2.f14467w = bVar.f14367m;
            bVar2.f14468x = bVar.f14368n;
            bVar2.f14469y = bVar.f14369o;
            bVar2.f14470z = bVar.f14332P;
            bVar2.f14410A = bVar.f14333Q;
            bVar2.f14411B = bVar.f14334R;
            bVar2.f14446f = bVar.f14347c;
            bVar2.f14442d = bVar.f14343a;
            bVar2.f14444e = bVar.f14345b;
            bVar2.f14438b = ((ViewGroup.MarginLayoutParams) bVar).width;
            bVar2.f14440c = ((ViewGroup.MarginLayoutParams) bVar).height;
            bVar2.f14412C = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            bVar2.f14413D = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            bVar2.f14414E = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            bVar2.f14415F = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            bVar2.f14424O = bVar.f14321E;
            bVar2.f14425P = bVar.f14320D;
            bVar2.f14427R = bVar.f14323G;
            bVar2.f14426Q = bVar.f14322F;
            bVar2.f14449g0 = bVar.f14335S;
            bVar2.f14451h0 = bVar.f14336T;
            bVar2.f14428S = bVar.f14324H;
            bVar2.f14429T = bVar.f14325I;
            bVar2.f14430U = bVar.f14328L;
            bVar2.f14431V = bVar.f14329M;
            bVar2.f14432W = bVar.f14326J;
            bVar2.f14433X = bVar.f14327K;
            bVar2.f14434Y = bVar.f14330N;
            bVar2.f14435Z = bVar.f14331O;
            bVar2.f14447f0 = bVar.f14337U;
            bVar2.f14419J = bVar.f14375u;
            bVar2.f14421L = bVar.f14377w;
            bVar2.f14418I = bVar.f14374t;
            bVar2.f14420K = bVar.f14376v;
            bVar2.f14423N = bVar.f14378x;
            bVar2.f14422M = bVar.f14379y;
            bVar2.f14416G = bVar.getMarginEnd();
            bVar2.f14417H = bVar.getMarginStart();
        }

        public final void c(int i10, androidx.constraintlayout.widget.d.a aVar) {
            b(i10, aVar);
            this.f14404b.f14478c = aVar.f14494m0;
            float f10 = aVar.f14497p0;
            e eVar = this.f14407e;
            eVar.f14481a = f10;
            eVar.f14482b = aVar.f14498q0;
            eVar.f14483c = aVar.f14499r0;
            eVar.f14484d = aVar.f14500s0;
            eVar.f14485e = aVar.f14501t0;
            eVar.f14486f = aVar.f14502u0;
            eVar.f14487g = aVar.f14503v0;
            eVar.f14488h = aVar.f14504w0;
            eVar.f14489i = aVar.f14505x0;
            eVar.f14490j = aVar.f14506y0;
            eVar.f14492l = aVar.f14496o0;
            eVar.f14491k = aVar.f14495n0;
        }

        public final Object clone() {
            a aVar = new a();
            b bVar = aVar.f14406d;
            bVar.getClass();
            b bVar2 = this.f14406d;
            bVar.f14436a = bVar2.f14436a;
            bVar.f14438b = bVar2.f14438b;
            bVar.f14440c = bVar2.f14440c;
            bVar.f14442d = bVar2.f14442d;
            bVar.f14444e = bVar2.f14444e;
            bVar.f14446f = bVar2.f14446f;
            bVar.f14448g = bVar2.f14448g;
            bVar.f14450h = bVar2.f14450h;
            bVar.f14452i = bVar2.f14452i;
            bVar.f14454j = bVar2.f14454j;
            bVar.f14455k = bVar2.f14455k;
            bVar.f14456l = bVar2.f14456l;
            bVar.f14457m = bVar2.f14457m;
            bVar.f14458n = bVar2.f14458n;
            bVar.f14459o = bVar2.f14459o;
            bVar.f14460p = bVar2.f14460p;
            bVar.f14461q = bVar2.f14461q;
            bVar.f14462r = bVar2.f14462r;
            bVar.f14463s = bVar2.f14463s;
            bVar.f14464t = bVar2.f14464t;
            bVar.f14465u = bVar2.f14465u;
            bVar.f14466v = bVar2.f14466v;
            bVar.f14467w = bVar2.f14467w;
            bVar.f14468x = bVar2.f14468x;
            bVar.f14469y = bVar2.f14469y;
            bVar.f14470z = bVar2.f14470z;
            bVar.f14410A = bVar2.f14410A;
            bVar.f14411B = bVar2.f14411B;
            bVar.f14412C = bVar2.f14412C;
            bVar.f14413D = bVar2.f14413D;
            bVar.f14414E = bVar2.f14414E;
            bVar.f14415F = bVar2.f14415F;
            bVar.f14416G = bVar2.f14416G;
            bVar.f14417H = bVar2.f14417H;
            bVar.f14418I = bVar2.f14418I;
            bVar.f14419J = bVar2.f14419J;
            bVar.f14420K = bVar2.f14420K;
            bVar.f14421L = bVar2.f14421L;
            bVar.f14422M = bVar2.f14422M;
            bVar.f14423N = bVar2.f14423N;
            bVar.f14424O = bVar2.f14424O;
            bVar.f14425P = bVar2.f14425P;
            bVar.f14426Q = bVar2.f14426Q;
            bVar.f14427R = bVar2.f14427R;
            bVar.f14428S = bVar2.f14428S;
            bVar.f14429T = bVar2.f14429T;
            bVar.f14430U = bVar2.f14430U;
            bVar.f14431V = bVar2.f14431V;
            bVar.f14432W = bVar2.f14432W;
            bVar.f14433X = bVar2.f14433X;
            bVar.f14434Y = bVar2.f14434Y;
            bVar.f14435Z = bVar2.f14435Z;
            bVar.f14437a0 = bVar2.f14437a0;
            bVar.f14439b0 = bVar2.f14439b0;
            bVar.f14441c0 = bVar2.f14441c0;
            bVar.f14447f0 = bVar2.f14447f0;
            int[] iArr = bVar2.f14443d0;
            if (iArr != null) {
                bVar.f14443d0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                bVar.f14443d0 = null;
            }
            bVar.f14445e0 = bVar2.f14445e0;
            bVar.f14449g0 = bVar2.f14449g0;
            bVar.f14451h0 = bVar2.f14451h0;
            bVar.f14453i0 = bVar2.f14453i0;
            C0185c c0185c = aVar.f14405c;
            c0185c.getClass();
            C0185c c0185c2 = this.f14405c;
            c0185c2.getClass();
            c0185c.f14472a = c0185c2.f14472a;
            c0185c.f14473b = c0185c2.f14473b;
            c0185c.f14475d = c0185c2.f14475d;
            c0185c.f14474c = c0185c2.f14474c;
            d dVar = aVar.f14404b;
            dVar.getClass();
            d dVar2 = this.f14404b;
            dVar2.getClass();
            dVar.f14476a = dVar2.f14476a;
            dVar.f14478c = dVar2.f14478c;
            dVar.f14479d = dVar2.f14479d;
            dVar.f14477b = dVar2.f14477b;
            e eVar = aVar.f14407e;
            eVar.getClass();
            e eVar2 = this.f14407e;
            eVar2.getClass();
            eVar.f14481a = eVar2.f14481a;
            eVar.f14482b = eVar2.f14482b;
            eVar.f14483c = eVar2.f14483c;
            eVar.f14484d = eVar2.f14484d;
            eVar.f14485e = eVar2.f14485e;
            eVar.f14486f = eVar2.f14486f;
            eVar.f14487g = eVar2.f14487g;
            eVar.f14488h = eVar2.f14488h;
            eVar.f14489i = eVar2.f14489i;
            eVar.f14490j = eVar2.f14490j;
            eVar.f14491k = eVar2.f14491k;
            eVar.f14492l = eVar2.f14492l;
            aVar.f14403a = this.f14403a;
            return aVar;
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class b {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public static final SparseIntArray f14409j0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14440c;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int[] f14443d0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public String f14445e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f14447f0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f14436a = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14442d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14444e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f14446f = -1.0f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14448g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14450h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14452i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14454j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f14455k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f14456l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f14457m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f14458n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f14459o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f14460p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f14461q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f14462r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f14463s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f14464t = 0.5f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f14465u = 0.5f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public String f14466v = null;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f14467w = -1;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f14468x = 0;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f14469y = 0.0f;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f14470z = -1;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f14410A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f14411B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f14412C = -1;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f14413D = -1;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public int f14414E = -1;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f14415F = -1;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public int f14416G = -1;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f14417H = -1;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public int f14418I = -1;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public int f14419J = -1;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public int f14420K = -1;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f14421L = -1;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f14422M = -1;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public int f14423N = -1;

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public float f14424O = -1.0f;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public float f14425P = -1.0f;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f14426Q = 0;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f14427R = 0;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public int f14428S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public int f14429T = 0;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public int f14430U = -1;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public int f14431V = -1;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public int f14432W = -1;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public int f14433X = -1;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public float f14434Y = 1.0f;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public float f14435Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public int f14437a0 = -1;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f14439b0 = 0;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f14441c0 = -1;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public boolean f14449g0 = false;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f14451h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f14453i0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f14409j0 = sparseIntArray;
            sparseIntArray.append(38, 24);
            sparseIntArray.append(39, 25);
            sparseIntArray.append(41, 28);
            sparseIntArray.append(42, 29);
            sparseIntArray.append(47, 35);
            sparseIntArray.append(46, 34);
            sparseIntArray.append(20, 4);
            sparseIntArray.append(19, 3);
            sparseIntArray.append(17, 1);
            sparseIntArray.append(55, 6);
            sparseIntArray.append(56, 7);
            sparseIntArray.append(27, 17);
            sparseIntArray.append(28, 18);
            sparseIntArray.append(29, 19);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(43, 31);
            sparseIntArray.append(44, 32);
            sparseIntArray.append(26, 10);
            sparseIntArray.append(25, 9);
            sparseIntArray.append(59, 13);
            sparseIntArray.append(62, 16);
            sparseIntArray.append(60, 14);
            sparseIntArray.append(57, 11);
            sparseIntArray.append(61, 15);
            sparseIntArray.append(58, 12);
            sparseIntArray.append(50, 38);
            sparseIntArray.append(36, 37);
            sparseIntArray.append(35, 39);
            sparseIntArray.append(49, 40);
            sparseIntArray.append(34, 20);
            sparseIntArray.append(48, 36);
            sparseIntArray.append(24, 5);
            sparseIntArray.append(37, 76);
            sparseIntArray.append(45, 76);
            sparseIntArray.append(40, 76);
            sparseIntArray.append(18, 76);
            sparseIntArray.append(16, 76);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(21, 61);
            sparseIntArray.append(23, 62);
            sparseIntArray.append(22, 63);
            sparseIntArray.append(54, 69);
            sparseIntArray.append(33, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33019f);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                SparseIntArray sparseIntArray = f14409j0;
                int i11 = sparseIntArray.get(index);
                if (i11 == 80) {
                    this.f14449g0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14449g0);
                } else if (i11 != 81) {
                    switch (i11) {
                        case 1:
                            this.f14459o = c.f(typedArrayObtainStyledAttributes, index, this.f14459o);
                            break;
                        case 2:
                            this.f14415F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14415F);
                            break;
                        case 3:
                            this.f14458n = c.f(typedArrayObtainStyledAttributes, index, this.f14458n);
                            break;
                        case 4:
                            this.f14457m = c.f(typedArrayObtainStyledAttributes, index, this.f14457m);
                            break;
                        case 5:
                            this.f14466v = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f14470z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14470z);
                            break;
                        case 7:
                            this.f14410A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14410A);
                            break;
                        case 8:
                            this.f14416G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14416G);
                            break;
                        case 9:
                            this.f14463s = c.f(typedArrayObtainStyledAttributes, index, this.f14463s);
                            break;
                        case 10:
                            this.f14462r = c.f(typedArrayObtainStyledAttributes, index, this.f14462r);
                            break;
                        case 11:
                            this.f14421L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14421L);
                            break;
                        case 12:
                            this.f14422M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14422M);
                            break;
                        case 13:
                            this.f14418I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14418I);
                            break;
                        case 14:
                            this.f14420K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14420K);
                            break;
                        case 15:
                            this.f14423N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14423N);
                            break;
                        case 16:
                            this.f14419J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14419J);
                            break;
                        case 17:
                            this.f14442d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14442d);
                            break;
                        case 18:
                            this.f14444e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14444e);
                            break;
                        case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                            this.f14446f = typedArrayObtainStyledAttributes.getFloat(index, this.f14446f);
                            break;
                        case 20:
                            this.f14464t = typedArrayObtainStyledAttributes.getFloat(index, this.f14464t);
                            break;
                        case 21:
                            this.f14440c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f14440c);
                            break;
                        case Build.API_LEVELS.API_22 /* 22 */:
                            this.f14438b = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f14438b);
                            break;
                        case Build.API_LEVELS.API_23 /* 23 */:
                            this.f14412C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14412C);
                            break;
                        case 24:
                            this.f14448g = c.f(typedArrayObtainStyledAttributes, index, this.f14448g);
                            break;
                        case 25:
                            this.f14450h = c.f(typedArrayObtainStyledAttributes, index, this.f14450h);
                            break;
                        case 26:
                            this.f14411B = typedArrayObtainStyledAttributes.getInt(index, this.f14411B);
                            break;
                        case 27:
                            this.f14413D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14413D);
                            break;
                        case 28:
                            this.f14452i = c.f(typedArrayObtainStyledAttributes, index, this.f14452i);
                            break;
                        case 29:
                            this.f14454j = c.f(typedArrayObtainStyledAttributes, index, this.f14454j);
                            break;
                        case 30:
                            this.f14417H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14417H);
                            break;
                        case 31:
                            this.f14460p = c.f(typedArrayObtainStyledAttributes, index, this.f14460p);
                            break;
                        case 32:
                            this.f14461q = c.f(typedArrayObtainStyledAttributes, index, this.f14461q);
                            break;
                        case Build.API_LEVELS.API_33 /* 33 */:
                            this.f14414E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14414E);
                            break;
                        case Build.API_LEVELS.API_34 /* 34 */:
                            this.f14456l = c.f(typedArrayObtainStyledAttributes, index, this.f14456l);
                            break;
                        case 35:
                            this.f14455k = c.f(typedArrayObtainStyledAttributes, index, this.f14455k);
                            break;
                        case Build.API_LEVELS.API_36 /* 36 */:
                            this.f14465u = typedArrayObtainStyledAttributes.getFloat(index, this.f14465u);
                            break;
                        case 37:
                            this.f14425P = typedArrayObtainStyledAttributes.getFloat(index, this.f14425P);
                            break;
                        case 38:
                            this.f14424O = typedArrayObtainStyledAttributes.getFloat(index, this.f14424O);
                            break;
                        case 39:
                            this.f14426Q = typedArrayObtainStyledAttributes.getInt(index, this.f14426Q);
                            break;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            this.f14427R = typedArrayObtainStyledAttributes.getInt(index, this.f14427R);
                            break;
                        default:
                            switch (i11) {
                                case 54:
                                    this.f14428S = typedArrayObtainStyledAttributes.getInt(index, this.f14428S);
                                    break;
                                case 55:
                                    this.f14429T = typedArrayObtainStyledAttributes.getInt(index, this.f14429T);
                                    break;
                                case 56:
                                    this.f14430U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14430U);
                                    break;
                                case 57:
                                    this.f14431V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14431V);
                                    break;
                                case 58:
                                    this.f14432W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14432W);
                                    break;
                                case 59:
                                    this.f14433X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14433X);
                                    break;
                                default:
                                    switch (i11) {
                                        case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                                            this.f14467w = c.f(typedArrayObtainStyledAttributes, index, this.f14467w);
                                            break;
                                        case 62:
                                            this.f14468x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14468x);
                                            break;
                                        case 63:
                                            this.f14469y = typedArrayObtainStyledAttributes.getFloat(index, this.f14469y);
                                            break;
                                        default:
                                            switch (i11) {
                                                case 69:
                                                    this.f14434Y = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 70:
                                                    this.f14435Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    break;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    break;
                                                case 72:
                                                    this.f14437a0 = typedArrayObtainStyledAttributes.getInt(index, this.f14437a0);
                                                    break;
                                                case 73:
                                                    this.f14439b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14439b0);
                                                    break;
                                                case 74:
                                                    this.f14445e0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                case 75:
                                                    this.f14453i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14453i0);
                                                    break;
                                                case 76:
                                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                    break;
                                                case 77:
                                                    this.f14447f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    break;
                                                default:
                                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f14451h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14451h0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class C0185c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final SparseIntArray f14471e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14472a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14473b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f14474c = Float.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f14475d = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f14471e = sparseIntArray;
            sparseIntArray.append(2, 1);
            sparseIntArray.append(4, 2);
            sparseIntArray.append(5, 3);
            sparseIntArray.append(1, 4);
            sparseIntArray.append(0, 5);
            sparseIntArray.append(3, 6);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33020g);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f14471e.get(index)) {
                    case 1:
                        this.f14475d = typedArrayObtainStyledAttributes.getFloat(index, this.f14475d);
                        break;
                    case 2:
                        this.f14473b = typedArrayObtainStyledAttributes.getInt(index, this.f14473b);
                        break;
                    case 3:
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            String str = p127i0.a.f28717a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f14472a = c.f(typedArrayObtainStyledAttributes, index, this.f14472a);
                        break;
                    case 6:
                        this.f14474c = typedArrayObtainStyledAttributes.getFloat(index, this.f14474c);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14476a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14477b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f14478c = 1.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f14479d = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33021h);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 1) {
                    this.f14478c = typedArrayObtainStyledAttributes.getFloat(index, this.f14478c);
                } else if (index == 0) {
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, this.f14476a);
                    this.f14476a = i11;
                    this.f14476a = c.f14398d[i11];
                } else if (index == 4) {
                    this.f14477b = typedArrayObtainStyledAttributes.getInt(index, this.f14477b);
                } else if (index == 3) {
                    this.f14479d = typedArrayObtainStyledAttributes.getFloat(index, this.f14479d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: ConstraintSet.java */
    public static class e {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final SparseIntArray f14480m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f14481a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f14482b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f14483c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f14484d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f14485e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f14486f = Float.NaN;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f14487g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f14488h = 0.0f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f14489i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f14490j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f14491k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f14492l = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f14480m = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33023j);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                switch (f14480m.get(index)) {
                    case 1:
                        this.f14481a = typedArrayObtainStyledAttributes.getFloat(index, this.f14481a);
                        break;
                    case 2:
                        this.f14482b = typedArrayObtainStyledAttributes.getFloat(index, this.f14482b);
                        break;
                    case 3:
                        this.f14483c = typedArrayObtainStyledAttributes.getFloat(index, this.f14483c);
                        break;
                    case 4:
                        this.f14484d = typedArrayObtainStyledAttributes.getFloat(index, this.f14484d);
                        break;
                    case 5:
                        this.f14485e = typedArrayObtainStyledAttributes.getFloat(index, this.f14485e);
                        break;
                    case 6:
                        this.f14486f = typedArrayObtainStyledAttributes.getDimension(index, this.f14486f);
                        break;
                    case 7:
                        this.f14487g = typedArrayObtainStyledAttributes.getDimension(index, this.f14487g);
                        break;
                    case 8:
                        this.f14488h = typedArrayObtainStyledAttributes.getDimension(index, this.f14488h);
                        break;
                    case 9:
                        this.f14489i = typedArrayObtainStyledAttributes.getDimension(index, this.f14489i);
                        break;
                    case 10:
                        this.f14490j = typedArrayObtainStyledAttributes.getDimension(index, this.f14490j);
                        break;
                    case 11:
                        this.f14491k = true;
                        this.f14492l = typedArrayObtainStyledAttributes.getDimension(index, this.f14492l);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f14399e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(106, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(107, 67);
        sparseIntArray.append(103, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(MlKitException.MODEL_HASH_MISMATCH, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(104, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] c(androidx.constraintlayout.widget.a aVar, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = aVar.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i10 = 0;
        int i11 = 0;
        while (i10 < strArrSplit.length) {
            String strTrim = strArrSplit[i10].trim();
            Integer num = null;
            try {
                iIntValue = p176l0.c.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && aVar.isInEditMode() && (aVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) aVar.getParent();
                if (strTrim != null) {
                    HashMap<String, Integer> map = constraintLayout.f14313m;
                    if (map != null && map.containsKey(strTrim)) {
                        num = constraintLayout.f14313m.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (num != null && (num instanceof Integer)) {
                    iIntValue = num.intValue();
                }
            }
            iArr[i11] = iIntValue;
            i10++;
            i11++;
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    public static a d(Context context, AttributeSet attributeSet) {
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p176l0.d.f33014a);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            d dVar = aVar.f14404b;
            C0185c c0185c = aVar.f14405c;
            e eVar = aVar.f14407e;
            b bVar = aVar.f14406d;
            if (index != 1 && 23 != index && 24 != index) {
                c0185c.getClass();
                bVar.getClass();
                dVar.getClass();
                eVar.getClass();
            }
            SparseIntArray sparseIntArray = f14399e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    bVar.f14459o = f(typedArrayObtainStyledAttributes, index, bVar.f14459o);
                    break;
                case 2:
                    bVar.f14415F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14415F);
                    break;
                case 3:
                    bVar.f14458n = f(typedArrayObtainStyledAttributes, index, bVar.f14458n);
                    break;
                case 4:
                    bVar.f14457m = f(typedArrayObtainStyledAttributes, index, bVar.f14457m);
                    break;
                case 5:
                    bVar.f14466v = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    bVar.f14470z = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f14470z);
                    break;
                case 7:
                    bVar.f14410A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f14410A);
                    break;
                case 8:
                    bVar.f14416G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14416G);
                    break;
                case 9:
                    bVar.f14463s = f(typedArrayObtainStyledAttributes, index, bVar.f14463s);
                    break;
                case 10:
                    bVar.f14462r = f(typedArrayObtainStyledAttributes, index, bVar.f14462r);
                    break;
                case 11:
                    bVar.f14421L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14421L);
                    break;
                case 12:
                    bVar.f14422M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14422M);
                    break;
                case 13:
                    bVar.f14418I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14418I);
                    break;
                case 14:
                    bVar.f14420K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14420K);
                    break;
                case 15:
                    bVar.f14423N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14423N);
                    break;
                case 16:
                    bVar.f14419J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14419J);
                    break;
                case 17:
                    bVar.f14442d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f14442d);
                    break;
                case 18:
                    bVar.f14444e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f14444e);
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    bVar.f14446f = typedArrayObtainStyledAttributes.getFloat(index, bVar.f14446f);
                    break;
                case 20:
                    bVar.f14464t = typedArrayObtainStyledAttributes.getFloat(index, bVar.f14464t);
                    break;
                case 21:
                    bVar.f14440c = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f14440c);
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    int i11 = typedArrayObtainStyledAttributes.getInt(index, dVar.f14476a);
                    dVar.f14476a = i11;
                    dVar.f14476a = f14398d[i11];
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    bVar.f14438b = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f14438b);
                    break;
                case 24:
                    bVar.f14412C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14412C);
                    break;
                case 25:
                    bVar.f14448g = f(typedArrayObtainStyledAttributes, index, bVar.f14448g);
                    break;
                case 26:
                    bVar.f14450h = f(typedArrayObtainStyledAttributes, index, bVar.f14450h);
                    break;
                case 27:
                    bVar.f14411B = typedArrayObtainStyledAttributes.getInt(index, bVar.f14411B);
                    break;
                case 28:
                    bVar.f14413D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14413D);
                    break;
                case 29:
                    bVar.f14452i = f(typedArrayObtainStyledAttributes, index, bVar.f14452i);
                    break;
                case 30:
                    bVar.f14454j = f(typedArrayObtainStyledAttributes, index, bVar.f14454j);
                    break;
                case 31:
                    bVar.f14417H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14417H);
                    break;
                case 32:
                    bVar.f14460p = f(typedArrayObtainStyledAttributes, index, bVar.f14460p);
                    break;
                case Build.API_LEVELS.API_33 /* 33 */:
                    bVar.f14461q = f(typedArrayObtainStyledAttributes, index, bVar.f14461q);
                    break;
                case Build.API_LEVELS.API_34 /* 34 */:
                    bVar.f14414E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14414E);
                    break;
                case 35:
                    bVar.f14456l = f(typedArrayObtainStyledAttributes, index, bVar.f14456l);
                    break;
                case Build.API_LEVELS.API_36 /* 36 */:
                    bVar.f14455k = f(typedArrayObtainStyledAttributes, index, bVar.f14455k);
                    break;
                case 37:
                    bVar.f14465u = typedArrayObtainStyledAttributes.getFloat(index, bVar.f14465u);
                    break;
                case 38:
                    aVar.f14403a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f14403a);
                    break;
                case 39:
                    bVar.f14425P = typedArrayObtainStyledAttributes.getFloat(index, bVar.f14425P);
                    break;
                case RequestError.NETWORK_FAILURE /* 40 */:
                    bVar.f14424O = typedArrayObtainStyledAttributes.getFloat(index, bVar.f14424O);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    bVar.f14426Q = typedArrayObtainStyledAttributes.getInt(index, bVar.f14426Q);
                    break;
                case 42:
                    bVar.f14427R = typedArrayObtainStyledAttributes.getInt(index, bVar.f14427R);
                    break;
                case 43:
                    dVar.f14478c = typedArrayObtainStyledAttributes.getFloat(index, dVar.f14478c);
                    break;
                case 44:
                    eVar.f14491k = true;
                    eVar.f14492l = typedArrayObtainStyledAttributes.getDimension(index, eVar.f14492l);
                    break;
                case 45:
                    eVar.f14482b = typedArrayObtainStyledAttributes.getFloat(index, eVar.f14482b);
                    break;
                case 46:
                    eVar.f14483c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f14483c);
                    break;
                case 47:
                    eVar.f14484d = typedArrayObtainStyledAttributes.getFloat(index, eVar.f14484d);
                    break;
                case 48:
                    eVar.f14485e = typedArrayObtainStyledAttributes.getFloat(index, eVar.f14485e);
                    break;
                case 49:
                    eVar.f14486f = typedArrayObtainStyledAttributes.getDimension(index, eVar.f14486f);
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    eVar.f14487g = typedArrayObtainStyledAttributes.getDimension(index, eVar.f14487g);
                    break;
                case 51:
                    eVar.f14488h = typedArrayObtainStyledAttributes.getDimension(index, eVar.f14488h);
                    break;
                case 52:
                    eVar.f14489i = typedArrayObtainStyledAttributes.getDimension(index, eVar.f14489i);
                    break;
                case 53:
                    eVar.f14490j = typedArrayObtainStyledAttributes.getDimension(index, eVar.f14490j);
                    break;
                case 54:
                    bVar.f14428S = typedArrayObtainStyledAttributes.getInt(index, bVar.f14428S);
                    break;
                case 55:
                    bVar.f14429T = typedArrayObtainStyledAttributes.getInt(index, bVar.f14429T);
                    break;
                case 56:
                    bVar.f14430U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14430U);
                    break;
                case 57:
                    bVar.f14431V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14431V);
                    break;
                case 58:
                    bVar.f14432W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14432W);
                    break;
                case 59:
                    bVar.f14433X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14433X);
                    break;
                case AbstractActivityC2525f2.f24701q /* 60 */:
                    eVar.f14481a = typedArrayObtainStyledAttributes.getFloat(index, eVar.f14481a);
                    break;
                case AuthenticationHandler.MIN_API_VERSION /* 61 */:
                    bVar.f14467w = f(typedArrayObtainStyledAttributes, index, bVar.f14467w);
                    break;
                case 62:
                    bVar.f14468x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14468x);
                    break;
                case 63:
                    bVar.f14469y = typedArrayObtainStyledAttributes.getFloat(index, bVar.f14469y);
                    break;
                case 64:
                    c0185c.f14472a = f(typedArrayObtainStyledAttributes, index, c0185c.f14472a);
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                        c0185c.getClass();
                    } else {
                        String str = p127i0.a.f28717a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        c0185c.getClass();
                    }
                    break;
                case 66:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0185c.getClass();
                    break;
                case 67:
                    c0185c.f14475d = typedArrayObtainStyledAttributes.getFloat(index, c0185c.f14475d);
                    break;
                case 68:
                    dVar.f14479d = typedArrayObtainStyledAttributes.getFloat(index, dVar.f14479d);
                    break;
                case 69:
                    bVar.f14434Y = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    bVar.f14435Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    bVar.f14437a0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f14437a0);
                    break;
                case 73:
                    bVar.f14439b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f14439b0);
                    break;
                case 74:
                    bVar.f14445e0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 75:
                    bVar.f14453i0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f14453i0);
                    break;
                case 76:
                    c0185c.f14473b = typedArrayObtainStyledAttributes.getInt(index, c0185c.f14473b);
                    break;
                case 77:
                    bVar.f14447f0 = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 78:
                    dVar.f14477b = typedArrayObtainStyledAttributes.getInt(index, dVar.f14477b);
                    break;
                case 79:
                    c0185c.f14474c = typedArrayObtainStyledAttributes.getFloat(index, c0185c.f14474c);
                    break;
                case 80:
                    bVar.f14449g0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f14449g0);
                    break;
                case 81:
                    bVar.f14451h0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f14451h0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public static int f(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        int i10;
        int i11;
        int i12;
        HashMap<String, ConstraintAttribute> map;
        String resourceEntryName;
        c cVar = this;
        int i13 = 1;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map2 = cVar.f14402c;
        HashSet<Integer> hashSet = new HashSet(map2.keySet());
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = constraintLayout.getChildAt(i14);
            int id2 = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id2))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                }
                sb2.append(resourceEntryName);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (cVar.f14401b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (map2.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        a aVar = map2.get(Integer.valueOf(id2));
                        if (childAt instanceof androidx.constraintlayout.widget.a) {
                            aVar.f14406d.f14441c0 = i13;
                        }
                        int i15 = aVar.f14406d.f14441c0;
                        if (i15 != -1 && i15 == i13) {
                            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                            aVar2.setId(id2);
                            b bVar = aVar.f14406d;
                            aVar2.setType(bVar.f14437a0);
                            aVar2.setMargin(bVar.f14439b0);
                            aVar2.setAllowsGoneWidget(bVar.f14453i0);
                            int[] iArr = bVar.f14443d0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f14445e0;
                                if (str != null) {
                                    int[] iArrC = c(aVar2, str);
                                    bVar.f14443d0 = iArrC;
                                    aVar2.setReferencedIds(iArrC);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.a();
                        aVar.a(bVar2);
                        HashMap<String, ConstraintAttribute> map3 = aVar.f14408f;
                        Class<?> cls = childAt.getClass();
                        for (String str2 : map3.keySet()) {
                            ConstraintAttribute constraintAttribute = map3.get(str2);
                            String strK = l.k("set", str2);
                            try {
                                i12 = childCount;
                                try {
                                    switch (ConstraintAttribute.a.f14299a[constraintAttribute.f14293a.ordinal()]) {
                                        case 1:
                                            map = map3;
                                            cls.getMethod(strK, Integer.TYPE).invoke(childAt, Integer.valueOf(constraintAttribute.f14298f));
                                            break;
                                        case 2:
                                            Method method = cls.getMethod(strK, Drawable.class);
                                            map = map3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(constraintAttribute.f14298f);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e10) {
                                                e = e10;
                                                StringBuilder sbQ = C1443e.q(" Custom Attribute \"", str2, "\" not found on ");
                                                sbQ.append(cls.getName());
                                                Log.e("TransitionLayout", sbQ.toString());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e11) {
                                                e = e11;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + strK);
                                            } catch (InvocationTargetException e12) {
                                                e = e12;
                                                StringBuilder sbQ2 = C1443e.q(" Custom Attribute \"", str2, "\" not found on ");
                                                sbQ2.append(cls.getName());
                                                Log.e("TransitionLayout", sbQ2.toString());
                                                e.printStackTrace();
                                            }
                                            break;
                                        case 3:
                                            cls.getMethod(strK, Integer.TYPE).invoke(childAt, Integer.valueOf(constraintAttribute.f14294b));
                                            map = map3;
                                            break;
                                        case 4:
                                            cls.getMethod(strK, Float.TYPE).invoke(childAt, Float.valueOf(constraintAttribute.f14295c));
                                            map = map3;
                                            break;
                                        case 5:
                                            cls.getMethod(strK, CharSequence.class).invoke(childAt, constraintAttribute.f14296d);
                                            map = map3;
                                            break;
                                        case 6:
                                            cls.getMethod(strK, Boolean.TYPE).invoke(childAt, Boolean.valueOf(constraintAttribute.f14297e));
                                            map = map3;
                                            break;
                                        case 7:
                                            cls.getMethod(strK, Float.TYPE).invoke(childAt, Float.valueOf(constraintAttribute.f14295c));
                                            map = map3;
                                            break;
                                        default:
                                            map = map3;
                                            break;
                                    }
                                } catch (IllegalAccessException e13) {
                                    e = e13;
                                    map = map3;
                                    StringBuilder sbQ3 = C1443e.q(" Custom Attribute \"", str2, "\" not found on ");
                                    sbQ3.append(cls.getName());
                                    Log.e("TransitionLayout", sbQ3.toString());
                                    e.printStackTrace();
                                    map3 = map;
                                    childCount = i12;
                                } catch (NoSuchMethodException e14) {
                                    e = e14;
                                    map = map3;
                                    Log.e("TransitionLayout", e.getMessage());
                                    Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                    Log.e("TransitionLayout", cls.getName() + " must have a method " + strK);
                                    map3 = map;
                                    childCount = i12;
                                } catch (InvocationTargetException e15) {
                                    e = e15;
                                    map = map3;
                                    StringBuilder sbQ4 = C1443e.q(" Custom Attribute \"", str2, "\" not found on ");
                                    sbQ4.append(cls.getName());
                                    Log.e("TransitionLayout", sbQ4.toString());
                                    e.printStackTrace();
                                    map3 = map;
                                    childCount = i12;
                                }
                            } catch (IllegalAccessException e16) {
                                e = e16;
                                i12 = childCount;
                            } catch (NoSuchMethodException e17) {
                                e = e17;
                                i12 = childCount;
                            } catch (InvocationTargetException e18) {
                                e = e18;
                                i12 = childCount;
                            }
                            map3 = map;
                            childCount = i12;
                        }
                        i10 = childCount;
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f14404b;
                        if (dVar.f14477b == 0) {
                            childAt.setVisibility(dVar.f14476a);
                        }
                        childAt.setAlpha(dVar.f14478c);
                        e eVar = aVar.f14407e;
                        childAt.setRotation(eVar.f14481a);
                        childAt.setRotationX(eVar.f14482b);
                        childAt.setRotationY(eVar.f14483c);
                        childAt.setScaleX(eVar.f14484d);
                        childAt.setScaleY(eVar.f14485e);
                        if (!Float.isNaN(eVar.f14486f)) {
                            childAt.setPivotX(eVar.f14486f);
                        }
                        if (!Float.isNaN(eVar.f14487g)) {
                            childAt.setPivotY(eVar.f14487g);
                        }
                        childAt.setTranslationX(eVar.f14488h);
                        childAt.setTranslationY(eVar.f14489i);
                        childAt.setTranslationZ(eVar.f14490j);
                        if (eVar.f14491k) {
                            childAt.setElevation(eVar.f14492l);
                        }
                    } else {
                        i10 = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                    i11 = 1;
                }
                i14 += i11;
                i13 = i11;
                childCount = i10;
                cVar = this;
            }
            i11 = i13;
            i10 = childCount;
            i14 += i11;
            i13 = i11;
            childCount = i10;
            cVar = this;
        }
        for (Integer num : hashSet) {
            a aVar3 = map2.get(num);
            b bVar3 = aVar3.f14406d;
            int i16 = bVar3.f14441c0;
            if (i16 != -1 && i16 == 1) {
                androidx.constraintlayout.widget.a aVar4 = new androidx.constraintlayout.widget.a(constraintLayout.getContext());
                aVar4.setId(num.intValue());
                int[] iArr2 = bVar3.f14443d0;
                if (iArr2 != null) {
                    aVar4.setReferencedIds(iArr2);
                } else {
                    String str3 = bVar3.f14445e0;
                    if (str3 != null) {
                        int[] iArrC2 = c(aVar4, str3);
                        bVar3.f14443d0 = iArrC2;
                        aVar4.setReferencedIds(iArrC2);
                    }
                }
                aVar4.setType(bVar3.f14437a0);
                aVar4.setMargin(bVar3.f14439b0);
                int i17 = ConstraintLayout.f14300p;
                ConstraintLayout.b bVar4 = new ConstraintLayout.b(-2, -2);
                aVar4.g();
                aVar3.a(bVar4);
                constraintLayout.addView(aVar4, bVar4);
            }
            if (bVar3.f14436a) {
                View eVar2 = new androidx.constraintlayout.widget.e(constraintLayout.getContext());
                eVar2.setId(num.intValue());
                int i18 = ConstraintLayout.f14300p;
                ConstraintLayout.b bVar5 = new ConstraintLayout.b(-2, -2);
                aVar3.a(bVar5);
                constraintLayout.addView(eVar2, bVar5);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c cVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> map = cVar.f14402c;
        map.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (cVar.f14401b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id2))) {
                map.put(Integer.valueOf(id2), new a());
            }
            a aVar = map.get(Integer.valueOf(id2));
            HashMap<String, ConstraintAttribute> map2 = cVar.f14400a;
            HashMap<String, ConstraintAttribute> map3 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map2.keySet()) {
                ConstraintAttribute constraintAttribute = map2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        map3.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        map3.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                    }
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                } catch (NoSuchMethodException e11) {
                    e11.printStackTrace();
                } catch (InvocationTargetException e12) {
                    e12.printStackTrace();
                }
            }
            aVar.f14408f = map3;
            aVar.b(id2, bVar);
            int visibility = childAt.getVisibility();
            d dVar = aVar.f14404b;
            dVar.f14476a = visibility;
            dVar.f14478c = childAt.getAlpha();
            float rotation = childAt.getRotation();
            e eVar = aVar.f14407e;
            eVar.f14481a = rotation;
            eVar.f14482b = childAt.getRotationX();
            eVar.f14483c = childAt.getRotationY();
            eVar.f14484d = childAt.getScaleX();
            eVar.f14485e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                eVar.f14486f = pivotX;
                eVar.f14487g = pivotY;
            }
            eVar.f14488h = childAt.getTranslationX();
            eVar.f14489i = childAt.getTranslationY();
            eVar.f14490j = childAt.getTranslationZ();
            if (eVar.f14491k) {
                eVar.f14492l = childAt.getElevation();
            }
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) childAt;
                boolean z10 = aVar2.f14391i.f14145h0;
                b bVar2 = aVar.f14406d;
                bVar2.f14453i0 = z10;
                bVar2.f14443d0 = aVar2.getReferencedIds();
                bVar2.f14437a0 = aVar2.getType();
                bVar2.f14439b0 = aVar2.getMargin();
            }
            i10++;
            cVar = this;
        }
    }

    public final void e(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarD = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarD.f14406d.f14436a = true;
                    }
                    this.f14402c.put(Integer.valueOf(aVarD.f14403a), aVarD);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
