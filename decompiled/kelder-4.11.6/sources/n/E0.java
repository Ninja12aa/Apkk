package n;

import D.C0079f;
import D.W0;
import V.C0196l;
import android.content.Context;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import c0.C0714c;
import c0.C0715d;
import c0.C0716e;
import g3.C1419z;
import g3.J1;
import h.C1422a;
import java.util.Objects;
import java.util.concurrent.Executor;
import mx.kelder.R;
import o2.InterfaceC1662b;
import t2.InterfaceC1743c;
import t2.InterfaceC1744d;
import u2.InterfaceC1790c;

/* loaded from: classes.dex */
public final class E0 implements v0.d, InterfaceC1662b {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11035S;

    /* renamed from: T, reason: collision with root package name */
    public Object f11036T;

    /* renamed from: U, reason: collision with root package name */
    public Object f11037U;

    /* renamed from: V, reason: collision with root package name */
    public Object f11038V;

    /* renamed from: W, reason: collision with root package name */
    public Object f11039W;

    /* renamed from: X, reason: collision with root package name */
    public Object f11040X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f11041Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f11042Z;

    public /* synthetic */ E0() {
        this.f11035S = 1;
    }

    @Override // v0.d
    public Object get() {
        switch (this.f11035S) {
            case 2:
                C0079f c0079f = (C0079f) this.f11040X;
                int i5 = c0079f.f1093d;
                Range range = B.E0.f79p;
                Range range2 = (Range) this.f11042Z;
                int intValue = !Objects.equals(range2, range) ? ((Integer) range2.clamp(Integer.valueOf(i5))).intValue() : i5;
                Integer valueOf = Integer.valueOf(intValue);
                Integer valueOf2 = Integer.valueOf(i5);
                boolean equals = Objects.equals(range2, range);
                Object obj = range2;
                if (!equals) {
                    obj = "<UNSPECIFIED>";
                }
                B5.a.b("VidEncVdPrflRslvr", String.format("Resolved frame rate %dfps [Video profile frame rate: %dfps, Expected operating range: %s]", valueOf, valueOf2, obj));
                B5.a.b("VidEncVdPrflRslvr", "Resolved VIDEO frame rate: " + intValue + "fps");
                Range range3 = ((C0196l) this.f11038V).f3381c;
                B5.a.b("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
                int i6 = ((B.E) this.f11041Y).f78b;
                Size size = (Size) this.f11039W;
                int c6 = b0.c.c(c0079f.f1092c, i6, c0079f.f1097h, intValue, c0079f.f1093d, size.getWidth(), c0079f.f1094e, size.getHeight(), c0079f.f1095f, range3);
                String str = (String) this.f11036T;
                int i7 = c0079f.f1096g;
                C0716e a3 = b0.c.a(i7, str);
                C0714c d4 = C0715d.d();
                d4.f6411a = str;
                W0 w02 = (W0) this.f11037U;
                if (w02 == null) {
                    throw new NullPointerException("Null inputTimebase");
                }
                d4.f6417g = w02;
                d4.f6418h = size;
                d4.f6416f = Integer.valueOf(c6);
                d4.f6414d = Integer.valueOf(intValue);
                d4.f6412b = Integer.valueOf(i7);
                d4.f6419i = a3;
                return d4.a();
            default:
                return new s2.g((Context) ((C1422a) this.f11036T).f9862S, (n2.f) ((E4.a) this.f11037U).get(), (InterfaceC1744d) ((E4.a) this.f11038V).get(), (s2.c) ((J1) this.f11039W).get(), (Executor) ((E4.a) this.f11040X).get(), (InterfaceC1790c) ((E4.a) this.f11041Y).get(), new C1419z(14), new g3.D(13), (InterfaceC1743c) ((E4.a) this.f11042Z).get());
        }
    }

    public /* synthetic */ E0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i5) {
        this.f11035S = i5;
        this.f11036T = obj;
        this.f11037U = obj2;
        this.f11038V = obj3;
        this.f11039W = obj4;
        this.f11040X = obj5;
        this.f11041Y = obj6;
        this.f11042Z = obj7;
    }

    public E0(Context context) {
        this.f11035S = 0;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f11039W = layoutParams;
        this.f11040X = new Rect();
        this.f11041Y = new int[2];
        this.f11042Z = new int[2];
        this.f11036T = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f11037U = inflate;
        this.f11038V = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(E0.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = R.style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }
}
