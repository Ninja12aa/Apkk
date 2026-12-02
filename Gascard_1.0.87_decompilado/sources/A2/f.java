package A2;

import B.C0006d;
import B.InterfaceC0019j0;
import B0.G;
import B0.U;
import B0.Y;
import H.InterfaceC0096q0;
import K.m;
import L0.N;
import L0.s;
import L0.t;
import L2.w;
import O2.R5;
import U1.x;
import V4.M;
import V4.u;
import W2.A;
import W2.C;
import a0.k;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.barhopper.RecognitionOptions;
import f5.C0971L;
import f5.C0982e;
import g.C0997a;
import g.InterfaceC0998b;
import g5.C1025s;
import g5.InterfaceC1012f;
import h5.C1039a;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.googlemaps.J0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeoutException;
import m0.AbstractC1394c;
import m0.InterfaceC1392a;
import q.InterfaceC1555a;
import t2.o;
import u2.C1811j;
import u2.InterfaceC1812k;
import u2.l;
import u2.p;
import v2.v;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements p, K.c, InterfaceC1555a, InterfaceC0998b, y4.f, InterfaceC0096q0, k, N, InterfaceC1812k, b3.e, U3.p, M, b3.f, J0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f34H;

    /* renamed from: L, reason: collision with root package name */
    public Object f35L;

    public /* synthetic */ f(int i6, Object obj) {
        this.f34H = i6;
        this.f35L = obj;
    }

    @Override // K.c
    public void C(Throwable th) {
        switch (this.f34H) {
            case 1:
                ((InterfaceC0019j0) this.f35L).close();
                return;
            default:
                a0.i iVar = (a0.i) this.f35L;
                if (th instanceof TimeoutException) {
                    iVar.b(th);
                    return;
                } else {
                    iVar.a(Collections.EMPTY_LIST);
                    return;
                }
        }
    }

    @Override // u2.InterfaceC1812k
    public void G(Object obj) {
        C1811j c1811j;
        C0006d c0006d = ((L2.g) this.f35L).f1880f;
        synchronized (c0006d) {
            c0006d.f235H = false;
            c1811j = (C1811j) ((l) c0006d.f236L).f13538c;
        }
        if (c1811j != null) {
            ((L2.a) c0006d.f237M).b(c1811j, 2441);
        }
    }

    @Override // L0.N
    public View I(int i6) {
        return ((s) this.f35L).o(i6);
    }

    @Override // L0.N
    public int J() {
        return ((s) this.f35L).s();
    }

    @Override // L0.N
    public int M(View view) {
        return view.getRight() + ((t) view.getLayoutParams()).f1857a.right + ((ViewGroup.MarginLayoutParams) ((t) view.getLayoutParams())).rightMargin;
    }

    @Override // V4.M
    public void N(io.flutter.embedding.engine.renderer.l lVar) {
        ((V4.N) this.f35L).f4689b = lVar;
    }

    @Override // b3.e
    public void P(Exception exc) {
        Q2.i iVar = (Q2.i) this.f35L;
        if (exc instanceof o) {
            iVar.h(new Status(1, null, null, null));
        } else {
            iVar.h(new Status(3, null, null, null));
        }
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public void a(float f2) {
        ((A) this.f35L).f4816M = f2;
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        switch (this.f34H) {
            case 0:
                h hVar = new h(1, (b3.j) obj2);
                e eVar = (e) ((j) obj).q();
                a aVar = (a) this.f35L;
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(eVar.f1416g);
                int i6 = I2.a.f1469a;
                obtain.writeStrongBinder(hVar);
                I2.a.c(obtain, aVar);
                obtain.writeStrongBinder(null);
                eVar.c(obtain, 2);
                return;
            default:
                T2.c cVar = (T2.c) this.f35L;
                w wVar = (w) ((L2.h) obj).q();
                L2.d dVar = new L2.d(0, (b3.j) obj2);
                Parcel o6 = wVar.o();
                L2.b.b(o6, cVar);
                o6.writeStrongBinder(dVar);
                o6.writeString(null);
                wVar.r(o6, 63);
                return;
        }
    }

    @Override // q.InterfaceC1555a
    public Object apply(Object obj) {
        x xVar = (x) this.f35L;
        G g6 = xVar.f380m0;
        if (g6 != null) {
            return g6.f403Z.f7221a0;
        }
        return xVar.M().f7221a0;
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public void b(float f2) {
        A a6 = (A) this.f35L;
        boolean z3 = false;
        if (f2 >= 0.0f && f2 <= 1.0f) {
            z3 = true;
        }
        v.a("Transparency must be in the range [0..1]", z3);
        a6.f4818X = f2;
    }

    @Override // K.c, b3.f
    public void c(Object obj) {
        switch (this.f34H) {
            case 1:
                return;
            case 5:
                List list = (List) obj;
                list.getClass();
                ((a0.i) this.f35L).a(new ArrayList(list));
                return;
            default:
                ((b3.j) ((f) this.f35L).f35L).f6233a.q();
                return;
        }
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        boolean z3;
        boolean z4;
        switch (this.f34H) {
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                K.d dVar = (K.d) this.f35L;
                if (dVar.f1600L == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC1394c.f("The result can only set once!", z3);
                dVar.f1600L = iVar;
                return "FutureChain[" + dVar + "]";
            default:
                m mVar = (m) this.f35L;
                if (mVar.f1624Y == null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                AbstractC1394c.f("The result can only set once!", z4);
                mVar.f1624Y = iVar;
                return "ListFuture[" + this + "]";
        }
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public void e(boolean z3) {
        ((A) this.f35L).f4817Q = z3;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [P.n, java.util.AbstractMap, java.util.HashMap] */
    public void f(String str) {
        i5.a aVar = (i5.a) ((V0.a) this.f35L).f4558L;
        if (V0.a.f4556X == null) {
            ?? hashMap = new HashMap();
            hashMap.put("alias", 1010);
            hashMap.put("allScroll", 1013);
            hashMap.put("basic", 1000);
            hashMap.put("cell", 1006);
            hashMap.put("click", 1002);
            hashMap.put("contextMenu", 1001);
            hashMap.put("copy", 1011);
            hashMap.put("forbidden", 1012);
            hashMap.put("grab", 1020);
            hashMap.put("grabbing", 1021);
            hashMap.put("help", 1003);
            hashMap.put("move", 1013);
            hashMap.put("none", 0);
            hashMap.put("noDrop", 1012);
            hashMap.put("precise", 1007);
            hashMap.put("text", 1008);
            hashMap.put("resizeColumn", 1014);
            hashMap.put("resizeDown", 1015);
            hashMap.put("resizeUpLeft", 1016);
            hashMap.put("resizeDownRight", 1017);
            hashMap.put("resizeLeft", 1014);
            hashMap.put("resizeLeftRight", 1014);
            hashMap.put("resizeRight", 1014);
            hashMap.put("resizeRow", 1015);
            hashMap.put("resizeUp", 1015);
            hashMap.put("resizeUpDown", 1015);
            hashMap.put("resizeUpLeft", 1017);
            hashMap.put("resizeUpRight", 1016);
            hashMap.put("resizeUpLeftDownRight", 1017);
            hashMap.put("resizeUpRightDownLeft", 1016);
            hashMap.put("verticalText", 1009);
            hashMap.put("wait", 1004);
            hashMap.put("zoomIn", 1018);
            hashMap.put("zoomOut", 1019);
            V0.a.f4556X = hashMap;
        }
        aVar.setPointerIcon(PointerIcon.getSystemIcon(((u) aVar).getContext(), ((Integer) V0.a.f4556X.getOrDefault(str, 1000)).intValue()));
    }

    public String g(String str, String str2) {
        C1039a c1039a = (C1039a) this.f35L;
        Context context = c1039a.f7681b;
        if (str2 != null) {
            Locale a6 = C1039a.a(str2);
            Configuration configuration = new Configuration(c1039a.f7681b.getResources().getConfiguration());
            configuration.setLocale(a6);
            context = c1039a.f7681b.createConfigurationContext(configuration);
        }
        int identifier = context.getResources().getIdentifier(str, "string", c1039a.f7681b.getPackageName());
        if (identifier != 0) {
            return context.getResources().getString(identifier);
        }
        return null;
    }

    public C h() {
        try {
            V2.b bVar = (V2.b) this.f35L;
            Parcel n6 = bVar.n(bVar.o(), 3);
            C c6 = (C) M2.o.a(n6, C.CREATOR);
            n6.recycle();
            return c6;
        } catch (RemoteException e5) {
            throw new RuntimeException(e5);
        }
    }

    @Override // y4.f
    public B4.b i(String str, EnumC1927a enumC1927a, EnumMap enumMap) {
        if (enumC1927a == EnumC1927a.UPC_A) {
            return ((F4.g) this.f35L).i("0".concat(String.valueOf(str)), EnumC1927a.EAN_13, enumMap);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(enumC1927a)));
    }

    @Override // H.InterfaceC0096q0
    public void l(Object obj) {
        ((InterfaceC1392a) this.f35L).accept(obj);
    }

    @Override // U3.p
    public Object n() {
        switch (this.f34H) {
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                Type type = (Type) this.f35L;
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return new EnumMap((Class) type2);
                    }
                    throw new RuntimeException("Invalid EnumMap type: " + type.toString());
                }
                throw new RuntimeException("Invalid EnumMap type: " + type.toString());
            default:
                Constructor constructor = (Constructor) this.f35L;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e5) {
                    R5 r52 = X3.c.f5175a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e5);
                } catch (InstantiationException e6) {
                    throw new RuntimeException("Failed to invoke constructor '" + X3.c.b(constructor) + "' with no args", e6);
                } catch (InvocationTargetException e7) {
                    throw new RuntimeException("Failed to invoke constructor '" + X3.c.b(constructor) + "' with no args", e7.getCause());
                }
        }
    }

    @Override // H.InterfaceC0096q0
    public void onError(Throwable th) {
        E1.x.d("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
    }

    @Override // g.InterfaceC0998b
    public void p(Object obj) {
        C0997a c0997a = (C0997a) obj;
        Y y2 = (Y) this.f35L;
        U u6 = (U) y2.f444E.pollLast();
        if (u6 == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = u6.f435H;
        int i6 = u6.f436L;
        B0.C r6 = y2.f457c.r(str);
        if (r6 == null) {
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
            return;
        }
        r6.x(i6, c0997a.f7579H, c0997a.f7580L);
    }

    @Override // L0.N
    public int r() {
        s sVar = (s) this.f35L;
        return sVar.f1855f - sVar.t();
    }

    @Override // io.flutter.plugins.googlemaps.J0
    public void setVisible(boolean z3) {
        ((A) this.f35L).f4815L = z3;
    }

    @Override // V4.M
    public void v() {
        ((V4.N) this.f35L).f4689b = null;
    }

    @Override // L0.N
    public int y(View view) {
        return (view.getLeft() - ((t) view.getLayoutParams()).f1857a.left) - ((ViewGroup.MarginLayoutParams) ((t) view.getLayoutParams())).leftMargin;
    }

    public /* synthetic */ f(int i6, boolean z3) {
        this.f34H = i6;
    }

    public /* synthetic */ f(i iVar, a aVar) {
        this.f34H = 0;
        this.f35L = aVar;
    }

    public f(int i6) {
        this.f34H = i6;
        switch (i6) {
            case 29:
                this.f35L = new A();
                return;
            default:
                this.f35L = new F4.g(0);
                return;
        }
    }

    public f(InterfaceC1012f interfaceC1012f) {
        this.f34H = 24;
        new MethodChannel(interfaceC1012f, "flutter/keyboard", C1025s.f7650a, null).b(new C0982e(this));
    }

    public f(X4.b bVar) {
        this.f34H = 25;
        new MethodChannel(bVar, "flutter/spellcheck", C1025s.f7650a, null).b(new C0971L(this));
    }

    @Override // V4.M
    public void H() {
    }
}
