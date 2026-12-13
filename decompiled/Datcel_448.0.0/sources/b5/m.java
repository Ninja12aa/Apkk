package b5;

import B2.x;
import I.AbstractC0053b;
import I.RunnableC0054c;
import J2.C0081h;
import J2.InterfaceC0080g;
import U.B;
import U.InterfaceC0289n;
import U.L;
import U.P;
import U.m0;
import U.q0;
import V7.v;
import a1.C0355g;
import a3.InterfaceC0361b;
import a7.C0363a;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.print.PrintAttributes;
import android.print.PrintManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.core.content.FileProvider;
import androidx.lifecycle.G;
import b6.C0446a;
import b6.C0447b;
import b7.C0449a;
import b7.InterfaceC0450b;
import c4.AbstractC0530k;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.auth.zze;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.linn.datcel.R;
import e5.InterfaceC0682a;
import e5.u;
import e6.C0686a;
import f3.C0722a;
import g0.C0748u;
import g0.InterfaceC0741n;
import g5.C0759b;
import g5.C0764g;
import g5.C0768k;
import g5.C0771n;
import g5.H;
import g5.I;
import g5.M;
import g5.RunnableC0761d;
import i0.C0795a;
import i0.C0803i;
import j5.AbstractC0876n;
import j5.AbstractC0877o;
import j5.C0864b;
import j5.C0869g;
import j5.C0870h;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.Thread;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k3.AbstractC0909d;
import k3.InterfaceC0912g;
import k5.AbstractC0915b;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import l0.C0938V;
import l1.C0968a;
import l2.C0970b;
import l5.C0978a;
import o.AbstractC1019a;
import o5.s;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.XMLReaderUtils;
import p.A;
import r2.AbstractC1195i;
import u3.C1287f;
import x.C1432j;

/* loaded from: classes.dex */
public final class m implements InterfaceC0289n, Z6.p, InterfaceC0361b, InterfaceC0741n, u, io.flutter.plugin.platform.i, Y6.h, InterfaceC0912g {

    /* renamed from: d, reason: collision with root package name */
    public static C0449a f9449d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9450a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9451b;

    /* renamed from: c, reason: collision with root package name */
    public Object f9452c;

    public /* synthetic */ m(int i9, Object obj, Object obj2) {
        this.f9450a = i9;
        this.f9451b = obj;
        this.f9452c = obj2;
    }

    public static int L(V5.o oVar, V5.o oVar2) {
        return E2.e.H(V5.o.a(oVar, oVar2));
    }

    public static void P(HashMap hashMap, V5.o oVar) {
        Integer num = (Integer) hashMap.get(oVar);
        hashMap.put(oVar, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public static Z5.b a0(Z5.b bVar, V5.o oVar, V5.o oVar2, V5.o oVar3, V5.o oVar4, int i9, int i10) {
        float f9 = i9 - 0.5f;
        float f10 = i10 - 0.5f;
        return x.t(bVar, i9, i10, Z5.e.a(0.5f, 0.5f, f9, 0.5f, f9, f10, 0.5f, f10, oVar.f7104a, oVar.f7105b, oVar4.f7104a, oVar4.f7105b, oVar3.f7104a, oVar3.f7105b, oVar2.f7104a, oVar2.f7105b));
    }

    public static String w(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public void A(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.A(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void B(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.B(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void C(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.C(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void D(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        C0930M c0930m = (C0930M) this.f9451b;
        AbstractActivityC0918A abstractActivityC0918A = c0930m.f13790w.f14014c;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0930m.f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.D(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void E(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.E(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void F(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.F(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void G(AbstractComponentCallbacksC0965x f9, Bundle bundle, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.G(f9, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void H(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.H(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void I(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.I(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void J(AbstractComponentCallbacksC0965x f9, View v9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        kotlin.jvm.internal.k.f(v9, "v");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.J(f9, v9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void K(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.K(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public byte[] M(C0968a c0968a) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.f9451b;
        byteArrayOutputStream.reset();
        DataOutputStream dataOutputStream = (DataOutputStream) this.f9452c;
        try {
            dataOutputStream.writeBytes(c0968a.f14020a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(c0968a.f14021b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(c0968a.f14022c);
            dataOutputStream.writeLong(c0968a.f14023d);
            dataOutputStream.write(c0968a.f14024e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.google.gson.internal.k N(T5.a aVar) {
        String str;
        com.google.gson.internal.k vVar;
        int i9 = 11;
        int i10 = 10;
        int i11 = 9;
        int i12 = 8;
        int i13 = 6;
        int i14 = 5;
        Type g2 = aVar.g();
        Class f9 = aVar.f();
        HashMap hashMap = (HashMap) this.f9451b;
        if (hashMap.get(g2) != null) {
            throw new ClassCastException();
        }
        if (hashMap.get(f9) != null) {
            throw new ClassCastException();
        }
        com.google.gson.internal.k kVar = null;
        com.google.gson.internal.k c0363a = EnumSet.class.isAssignableFrom(f9) ? new C0363a(g2, i14) : f9 == EnumMap.class ? new G(g2, i13) : null;
        if (c0363a != null) {
            return c0363a;
        }
        com.google.gson.internal.d.e((ArrayList) this.f9452c);
        if (!Modifier.isAbstract(f9.getModifiers())) {
            try {
                Constructor declaredConstructor = f9.getDeclaredConstructor(new Class[0]);
                t2.c cVar = S5.c.f6291a;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e9) {
                    str = "Failed making constructor '" + S5.c.b(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e9.getMessage();
                }
                vVar = str != null ? new v(str, 2) : new C0363a(declaredConstructor, i13);
            } catch (NoSuchMethodException unused) {
            }
            if (vVar == null) {
                return vVar;
            }
            if (Collection.class.isAssignableFrom(f9)) {
                kVar = SortedSet.class.isAssignableFrom(f9) ? new C0355g(7) : Set.class.isAssignableFrom(f9) ? new Y7.b(i12) : Queue.class.isAssignableFrom(f9) ? new C0355g(i12) : new Y7.b(i11);
            } else if (Map.class.isAssignableFrom(f9)) {
                kVar = ConcurrentNavigableMap.class.isAssignableFrom(f9) ? new C0355g(i11) : ConcurrentMap.class.isAssignableFrom(f9) ? new Y7.b(i10) : SortedMap.class.isAssignableFrom(f9) ? new C0355g(i10) : (!(g2 instanceof ParameterizedType) || String.class.isAssignableFrom(T5.a.c(((ParameterizedType) g2).getActualTypeArguments()[0]).f())) ? new C0355g(i9) : new Y7.b(i9);
            }
            if (kVar != null) {
                return kVar;
            }
            String w9 = w(f9);
            return w9 != null ? new v(w9, 1) : new G(f9, i14);
        }
        vVar = null;
        if (vVar == null) {
        }
    }

    public String O(String str) {
        String str2 = (String) this.f9452c;
        Resources resources = (Resources) this.f9451b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public boolean Q(V5.o oVar) {
        float f9 = oVar.f7104a;
        if (f9 < 0.0f) {
            return false;
        }
        Z5.b bVar = (Z5.b) this.f9451b;
        if (f9 >= bVar.f8177a) {
            return false;
        }
        float f10 = oVar.f7105b;
        return f10 > 0.0f && f10 < ((float) bVar.f8178b);
    }

    public void R(c8.f fVar, boolean z8, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("completed", Boolean.valueOf(z8));
        hashMap.put("error", str);
        hashMap.put("job", Integer.valueOf(fVar.f9876g));
        ((Z6.r) this.f9452c).a("onCompleted", hashMap, null);
    }

    public void S(AbstractC1019a abstractC1019a) {
        C0938V c0938v = (C0938V) this.f9451b;
        ((ActionMode.Callback) c0938v.f13833b).onDestroyActionMode(c0938v.j(abstractC1019a));
        k.x xVar = (k.x) this.f9452c;
        if (xVar.f13620J != null) {
            xVar.f13657y.getDecorView().removeCallbacks(xVar.f13621K);
        }
        if (xVar.f13619I != null) {
            P p9 = xVar.f13622L;
            if (p9 != null) {
                p9.b();
            }
            P a2 = L.a(xVar.f13619I);
            a2.a(0.0f);
            xVar.f13622L = a2;
            a2.d(new k.p(this, 2));
        }
        xVar.f13618H = null;
        ViewGroup viewGroup = xVar.f13624N;
        WeakHashMap weakHashMap = L.f6624a;
        B.c(viewGroup);
        xVar.H();
    }

    public Task T(Object obj, s sVar) {
        C0764g c0764g = (C0764g) this.f9452c;
        AbstractC0877o.f(c0764g);
        new I(c0764g).g(obj);
        Object a2 = AbstractC0915b.a(obj);
        AbstractC0877o.e(a2);
        s a4 = AbstractC1195i.a(a2, sVar);
        C0870h h9 = AbstractC0876n.h();
        ((C0771n) this.f9451b).q(new D6.m(this, a4, h9, 3));
        return (Task) h9.f13395a;
    }

    public void U(p5.d dVar) {
        ((e5.x) this.f9452c).f11672i.execute(new RunnableC0054c(21, this, dVar, false));
    }

    public void V(c8.f fVar, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("job", Integer.valueOf(fVar.f9876g));
        if (str != null) {
            hashMap.put("error", str);
        }
        ((Z6.r) this.f9452c).a("onPageRasterEnd", hashMap, null);
    }

    public boolean W(AbstractC1019a abstractC1019a, p.l lVar) {
        ViewGroup viewGroup = ((k.x) this.f9452c).f13624N;
        WeakHashMap weakHashMap = L.f6624a;
        B.c(viewGroup);
        C0938V c0938v = (C0938V) this.f9451b;
        o.e j9 = c0938v.j(abstractC1019a);
        C1432j c1432j = (C1432j) c0938v.f13835d;
        Menu menu = (Menu) c1432j.get(lVar);
        if (menu == null) {
            menu = new A((Context) c0938v.f13834c, lVar);
            c1432j.put(lVar, menu);
        }
        return ((ActionMode.Callback) c0938v.f13833b).onPrepareActionMode(j9, menu);
    }

    public void X(String str) {
        ((C0864b) this.f9451b).execute(new RunnableC0761d((InterfaceC0682a) this.f9452c, str, 0));
    }

    public void Y(com.google.crypto.tink.internal.o oVar) {
        com.google.crypto.tink.internal.p pVar = new com.google.crypto.tink.internal.p(oVar.f10770a, J4.g.class);
        HashMap hashMap = (HashMap) this.f9451b;
        if (!hashMap.containsKey(pVar)) {
            hashMap.put(pVar, oVar);
            return;
        }
        com.google.crypto.tink.internal.o oVar2 = (com.google.crypto.tink.internal.o) hashMap.get(pVar);
        if (oVar2.equals(oVar) && oVar.equals(oVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + pVar);
    }

    public void Z(C4.n nVar) {
        if (nVar == null) {
            throw new NullPointerException("wrapper must be non-null");
        }
        Class c3 = nVar.c();
        HashMap hashMap = (HashMap) this.f9452c;
        if (!hashMap.containsKey(c3)) {
            hashMap.put(c3, nVar);
            return;
        }
        C4.n nVar2 = (C4.n) hashMap.get(c3);
        if (nVar2.equals(nVar) && nVar.equals(nVar2)) {
            return;
        }
        throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type" + c3);
    }

    @Override // g0.InterfaceC0741n
    public Object a() {
        return (g0.x) this.f9451b;
    }

    @Override // Y6.h
    public long b(Y6.c cVar) {
        return ((io.flutter.plugin.platform.p) this.f9451b).f12829J.b(cVar);
    }

    public void b0(String str) {
        p5.c cVar = (p5.c) this.f9451b;
        synchronized (cVar) {
            cVar.e((byte) 1, str.getBytes(p5.c.m));
        }
    }

    @Override // Y6.h
    public void c(boolean z8) {
        ((io.flutter.plugin.platform.p) ((io.flutter.plugin.platform.p) this.f9451b).f12829J.f12802b).f12824E = z8;
    }

    public s c0(C0764g c0764g) {
        return ((C0759b) ((M) this.f9451b).f12161a).A(((C0764g) this.f9452c).k(c0764g));
    }

    @Override // io.flutter.plugin.platform.i
    public void d(io.flutter.view.h hVar) {
        ((io.flutter.plugin.platform.p) this.f9451b).f12838v.f12773a = hVar;
        ((io.flutter.plugin.platform.o) this.f9452c).f12813u.f12773a = hVar;
    }

    public C0686a d0(V5.o oVar, V5.o oVar2) {
        int i9 = (int) oVar.f7104a;
        int i10 = (int) oVar.f7105b;
        int i11 = (int) oVar2.f7104a;
        int i12 = (int) oVar2.f7105b;
        boolean z8 = Math.abs(i12 - i10) > Math.abs(i11 - i9);
        if (z8) {
            i10 = i9;
            i9 = i10;
            i12 = i11;
            i11 = i12;
        }
        int abs = Math.abs(i11 - i9);
        int abs2 = Math.abs(i12 - i10);
        int i13 = (-abs) / 2;
        int i14 = i10 < i12 ? 1 : -1;
        int i15 = i9 >= i11 ? -1 : 1;
        int i16 = z8 ? i10 : i9;
        int i17 = z8 ? i9 : i10;
        Z5.b bVar = (Z5.b) this.f9451b;
        boolean b9 = bVar.b(i16, i17);
        int i18 = 0;
        while (i9 != i11) {
            int i19 = z8 ? i10 : i9;
            int i20 = i9;
            if (!z8) {
                i9 = i10;
            }
            boolean b10 = bVar.b(i19, i9);
            if (b10 != b9) {
                i18++;
                b9 = b10;
            }
            i13 += abs2;
            if (i13 > 0) {
                if (i10 == i12) {
                    break;
                }
                i10 += i14;
                i13 -= abs;
            }
            i9 = i20 + i15;
        }
        return new C0686a(oVar, oVar2, i18);
    }

    @Override // Y6.h
    public void e(int i9, double d4, double d7) {
        if (((io.flutter.plugin.platform.o) this.f9452c).k(i9) != null) {
            return;
        }
        ((io.flutter.plugin.platform.p) this.f9451b).f12829J.e(i9, d4, d7);
    }

    public int e0(Context context, com.google.android.gms.common.api.g gVar) {
        int i9;
        D.g(context);
        D.g(gVar);
        int i10 = 0;
        if (!gVar.requiresGooglePlayServices()) {
            return 0;
        }
        int minApkVersion = gVar.getMinApkVersion();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f9451b;
        synchronized (sparseIntArray) {
            i9 = sparseIntArray.get(minApkVersion, -1);
        }
        if (i9 != -1) {
            return i9;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.f9451b;
        synchronized (sparseIntArray2) {
            int i11 = 0;
            while (true) {
                try {
                    if (i11 >= sparseIntArray2.size()) {
                        i10 = -1;
                        break;
                    }
                    int keyAt = sparseIntArray2.keyAt(i11);
                    if (keyAt > minApkVersion && sparseIntArray2.get(keyAt) == 0) {
                        break;
                    }
                    i11++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i10 == -1) {
                i10 = ((C1287f) this.f9452c).c(context, minApkVersion);
            }
            sparseIntArray2.put(minApkVersion, i10);
        }
        return i10;
    }

    @Override // Y6.h
    public void f(int i9, int i10) {
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f9452c;
        if (oVar.k(i9) != null) {
            oVar.f12805C.f(i9, i10);
        } else {
            ((io.flutter.plugin.platform.p) this.f9451b).f12829J.f(i9, i10);
        }
    }

    @Override // e5.u
    public void g(String str, String str2) {
        switch (this.f9450a) {
            case 16:
                ((C0768k) this.f9452c).f12209a.m(((M) this.f9451b).c(C0771n.c(str, str2)));
                break;
            default:
                c c3 = C0771n.c(str, str2);
                H h9 = (H) this.f9452c;
                C0764g c0764g = h9.f12148b;
                C0771n c0771n = (C0771n) this.f9451b;
                C0771n.d(c0771n, "Persisted write", c0764g, c3);
                C0771n.e(c0771n, h9.f12147a, h9.f12148b, c3);
                break;
        }
    }

    @Override // w7.a
    public Object get() {
        return new f3.h(new Y7.b(18), new C0355g(17), C0722a.f11943f, (f3.j) ((Z2.e) this.f9451b).get(), (w7.a) this.f9452c);
    }

    @Override // io.flutter.plugin.platform.i
    public boolean h(int i9) {
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f9452c;
        if (oVar.k(i9) == null) {
            return ((io.flutter.plugin.platform.p) this.f9451b).h(i9);
        }
        oVar.getClass();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    @Override // U.InterfaceC0289n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q0 i(View view, q0 q0Var) {
        boolean z8;
        boolean z9;
        Y0.j jVar = (Y0.j) this.f9452c;
        int i9 = jVar.f7687a;
        D2.p pVar = (D2.p) this.f9451b;
        m0 m0Var = q0Var.f6712a;
        L.c f9 = m0Var.f(519);
        L.c f10 = m0Var.f(32);
        int i10 = f9.f4121b;
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) pVar.f1425c;
        bottomSheetBehavior.f10307w = i10;
        boolean e9 = AbstractC0530k.e(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        boolean z10 = bottomSheetBehavior.f10299o;
        if (z10) {
            int a2 = q0Var.a();
            bottomSheetBehavior.f10306v = a2;
            paddingBottom = a2 + jVar.f7689c;
        }
        int i11 = jVar.f7688b;
        boolean z11 = bottomSheetBehavior.f10300p;
        int i12 = f9.f4120a;
        if (z11) {
            paddingLeft = (e9 ? i11 : i9) + i12;
        }
        boolean z12 = bottomSheetBehavior.f10301q;
        int i13 = f9.f4122c;
        if (z12) {
            if (!e9) {
                i9 = i11;
            }
            paddingRight = i9 + i13;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z13 = true;
        if (!bottomSheetBehavior.f10303s || marginLayoutParams.leftMargin == i12) {
            z8 = false;
        } else {
            marginLayoutParams.leftMargin = i12;
            z8 = true;
        }
        if (bottomSheetBehavior.f10304t && marginLayoutParams.rightMargin != i13) {
            marginLayoutParams.rightMargin = i13;
            z8 = true;
        }
        if (bottomSheetBehavior.f10305u) {
            int i14 = marginLayoutParams.topMargin;
            int i15 = f9.f4121b;
            if (i14 != i15) {
                marginLayoutParams.topMargin = i15;
                if (z13) {
                    view.setLayoutParams(marginLayoutParams);
                }
                view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
                z9 = pVar.f1424b;
                if (z9) {
                    bottomSheetBehavior.m = f10.f4123d;
                }
                if (z10 && !z9) {
                    return q0Var;
                }
                bottomSheetBehavior.I();
                return q0Var;
            }
        }
        z13 = z8;
        if (z13) {
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        z9 = pVar.f1424b;
        if (z9) {
        }
        if (z10) {
        }
        bottomSheetBehavior.I();
        return q0Var;
    }

    @Override // Y6.h
    public void j(Y6.c cVar) {
        ((io.flutter.plugin.platform.p) this.f9451b).f12829J.j(cVar);
    }

    @Override // io.flutter.plugin.platform.i
    public View k(int i9) {
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f9452c;
        return oVar.k(i9) != null ? oVar.k(i9) : ((io.flutter.plugin.platform.p) this.f9451b).k(i9);
    }

    @Override // g0.InterfaceC0741n
    public boolean l(CharSequence charSequence, int i9, int i10, C0748u c0748u) {
        if ((c0748u.f12090c & 4) > 0) {
            return true;
        }
        if (((g0.x) this.f9451b) == null) {
            this.f9451b = new g0.x(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((C0355g) this.f9452c).getClass();
        ((g0.x) this.f9451b).setSpan(new g0.v(c0748u), i9, i10, 33);
        return true;
    }

    @Override // Y6.h
    public void m(int i9) {
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f9452c;
        if (oVar.k(i9) != null) {
            oVar.f12805C.m(i9);
        } else {
            ((io.flutter.plugin.platform.p) this.f9451b).f12829J.m(i9);
        }
    }

    @Override // k3.InterfaceC0912g
    public Object n(IBinder iBinder) {
        Bundle zzd = zze.zzb(iBinder).zzd((String) this.f9451b, (Bundle) this.f9452c);
        if (zzd == null) {
            AbstractC0909d.f13681c.f("Service call returned null.", new Object[0]);
            throw new IOException("Service unavailable.");
        }
        String string = zzd.getString("Error");
        if (zzd.getBoolean("booleanResult")) {
            return null;
        }
        throw new E0.l(string);
    }

    @Override // io.flutter.plugin.platform.i
    public void o() {
        ((io.flutter.plugin.platform.p) this.f9451b).o();
        ((io.flutter.plugin.platform.o) this.f9452c).o();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:309:0x0424, code lost:
    
        if (r5.equals("printingInfo") == false) goto L168;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Z6.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMethodCall(Z6.o oVar, Z6.q qVar) {
        char c3;
        int i9;
        boolean isLocationEnabled;
        List<ResolveInfo> queryIntentActivities;
        PackageManager.ResolveInfoFlags of;
        PrintAttributes.MediaSize mediaSize = null;
        switch (this.f9450a) {
            case 4:
                char c9 = 4;
                String str = oVar.f8214a;
                str.getClass();
                Context context = (Context) this.f9451b;
                switch (str.hashCode()) {
                    case -1166349563:
                        if (str.equals("printPdf")) {
                            c9 = 0;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -1084323842:
                        if (str.equals("convertHtml")) {
                            c9 = 1;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -743774061:
                        if (str.equals("sharePdf")) {
                            c9 = 2;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -236026315:
                        if (str.equals("rasterPdf")) {
                            c9 = 3;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 420548707:
                        break;
                    case 476556003:
                        if (str.equals("cancelJob")) {
                            c9 = 5;
                            break;
                        }
                        c9 = 65535;
                        break;
                    default:
                        c9 = 65535;
                        break;
                }
                switch (c9) {
                    case 0:
                        String str2 = (String) oVar.a("name");
                        Double d4 = (Double) oVar.a("width");
                        Double d7 = (Double) oVar.a("height");
                        c8.f fVar = new c8.f(context, this, ((Integer) oVar.a("job")).intValue());
                        fVar.f9874e = str2;
                        PrintAttributes.Builder builder = new PrintAttributes.Builder();
                        int intValue = Double.valueOf((d4.doubleValue() * 1000.0d) / 72.0d).intValue();
                        int intValue2 = Double.valueOf((d7.doubleValue() * 1000.0d) / 72.0d).intValue();
                        boolean z8 = intValue2 >= intValue;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(PrintAttributes.MediaSize.ISO_A0);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A1);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A2);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A3);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A4);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A5);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A6);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A7);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A8);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A9);
                        arrayList.add(PrintAttributes.MediaSize.ISO_A10);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B0);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B1);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B2);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B3);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B4);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B5);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B6);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B7);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B8);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B9);
                        arrayList.add(PrintAttributes.MediaSize.ISO_B10);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C0);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C1);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C2);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C3);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C4);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C5);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C6);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C7);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C8);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C9);
                        arrayList.add(PrintAttributes.MediaSize.ISO_C10);
                        arrayList.add(PrintAttributes.MediaSize.NA_LETTER);
                        arrayList.add(PrintAttributes.MediaSize.NA_GOVT_LETTER);
                        arrayList.add(PrintAttributes.MediaSize.NA_LEGAL);
                        arrayList.add(PrintAttributes.MediaSize.NA_JUNIOR_LEGAL);
                        arrayList.add(PrintAttributes.MediaSize.NA_LEDGER);
                        arrayList.add(PrintAttributes.MediaSize.NA_TABLOID);
                        arrayList.add(PrintAttributes.MediaSize.NA_INDEX_3X5);
                        arrayList.add(PrintAttributes.MediaSize.NA_INDEX_4X6);
                        arrayList.add(PrintAttributes.MediaSize.NA_INDEX_5X8);
                        arrayList.add(PrintAttributes.MediaSize.NA_MONARCH);
                        arrayList.add(PrintAttributes.MediaSize.NA_QUARTO);
                        arrayList.add(PrintAttributes.MediaSize.NA_FOOLSCAP);
                        arrayList.add(PrintAttributes.MediaSize.ROC_8K);
                        arrayList.add(PrintAttributes.MediaSize.ROC_16K);
                        arrayList.add(PrintAttributes.MediaSize.PRC_1);
                        arrayList.add(PrintAttributes.MediaSize.PRC_2);
                        arrayList.add(PrintAttributes.MediaSize.PRC_3);
                        arrayList.add(PrintAttributes.MediaSize.PRC_4);
                        arrayList.add(PrintAttributes.MediaSize.PRC_5);
                        arrayList.add(PrintAttributes.MediaSize.PRC_6);
                        arrayList.add(PrintAttributes.MediaSize.PRC_7);
                        arrayList.add(PrintAttributes.MediaSize.PRC_8);
                        arrayList.add(PrintAttributes.MediaSize.PRC_9);
                        arrayList.add(PrintAttributes.MediaSize.PRC_10);
                        arrayList.add(PrintAttributes.MediaSize.PRC_16K);
                        arrayList.add(PrintAttributes.MediaSize.OM_PA_KAI);
                        arrayList.add(PrintAttributes.MediaSize.OM_DAI_PA_KAI);
                        arrayList.add(PrintAttributes.MediaSize.OM_JUURO_KU_KAI);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B10);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B9);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B8);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B7);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B6);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B5);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B4);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B3);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B2);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B1);
                        arrayList.add(PrintAttributes.MediaSize.JIS_B0);
                        arrayList.add(PrintAttributes.MediaSize.JIS_EXEC);
                        arrayList.add(PrintAttributes.MediaSize.JPN_CHOU4);
                        arrayList.add(PrintAttributes.MediaSize.JPN_CHOU3);
                        arrayList.add(PrintAttributes.MediaSize.JPN_CHOU2);
                        arrayList.add(PrintAttributes.MediaSize.JPN_HAGAKI);
                        arrayList.add(PrintAttributes.MediaSize.JPN_OUFUKU);
                        arrayList.add(PrintAttributes.MediaSize.JPN_KAHU);
                        arrayList.add(PrintAttributes.MediaSize.JPN_KAKU2);
                        arrayList.add(PrintAttributes.MediaSize.JPN_YOU4);
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                PrintAttributes.MediaSize mediaSize2 = (PrintAttributes.MediaSize) it.next();
                                PrintAttributes.MediaSize asPortrait = z8 ? mediaSize2.asPortrait() : mediaSize2.asLandscape();
                                if (intValue + 20 >= asPortrait.getWidthMils() && intValue - 20 <= asPortrait.getWidthMils() && intValue2 + 20 >= asPortrait.getHeightMils() && intValue2 - 20 <= asPortrait.getHeightMils()) {
                                    mediaSize = asPortrait;
                                }
                            }
                        }
                        if (mediaSize == null) {
                            mediaSize = z8 ? PrintAttributes.MediaSize.UNKNOWN_PORTRAIT : PrintAttributes.MediaSize.UNKNOWN_LANDSCAPE;
                        }
                        builder.setMediaSize(mediaSize);
                        fVar.f9872c = c8.f.f9869h.print(str2, fVar, builder.build());
                        ((Y6.i) qVar).c(1);
                        return;
                    case 1:
                        Double d9 = (Double) oVar.a("width");
                        Double d10 = (Double) oVar.a("height");
                        Double d11 = (Double) oVar.a("marginLeft");
                        Double d12 = (Double) oVar.a("marginTop");
                        Double d13 = (Double) oVar.a("marginRight");
                        Double d14 = (Double) oVar.a("marginBottom");
                        c8.f fVar2 = new c8.f(context, this, ((Integer) oVar.a("job")).intValue());
                        PrintAttributes.Margins margins = new PrintAttributes.Margins(Double.valueOf(d11.doubleValue() * 1000.0d).intValue(), Double.valueOf((d12.doubleValue() * 1000.0d) / 72.0d).intValue(), Double.valueOf((d13.doubleValue() * 1000.0d) / 72.0d).intValue(), Double.valueOf((d14.doubleValue() * 1000.0d) / 72.0d).intValue());
                        PrintAttributes.MediaSize mediaSize3 = new PrintAttributes.MediaSize("flutter_printing", "Provided size", Double.valueOf((d9.doubleValue() * 1000.0d) / 72.0d).intValue(), Double.valueOf((d10.doubleValue() * 1000.0d) / 72.0d).intValue());
                        String str3 = (String) oVar.a("html");
                        String str4 = (String) oVar.a("baseUrl");
                        Context context2 = fVar2.f9870a;
                        Configuration configuration = context2.getResources().getConfiguration();
                        configuration.fontScale = 1.0f;
                        WebView webView = new WebView(context2.createConfigurationContext(configuration));
                        webView.loadDataWithBaseURL(str4, str3, "text/HTML", "UTF-8", null);
                        webView.setWebViewClient(new c8.e(fVar2, mediaSize3, margins, webView));
                        ((Y6.i) qVar).c(1);
                        return;
                    case 2:
                        byte[] bArr = (byte[]) oVar.a("doc");
                        String str5 = (String) oVar.a("name");
                        String str6 = (String) oVar.a("subject");
                        String str7 = (String) oVar.a("body");
                        ArrayList arrayList2 = (ArrayList) oVar.a("emails");
                        PrintManager printManager = c8.f.f9869h;
                        try {
                            File file = new File(context.getCacheDir(), "share");
                            if (!file.exists() && !file.mkdirs()) {
                                throw new IOException("Unable to create cache directory");
                            }
                            File file2 = new File(file, str5);
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            fileOutputStream.write(bArr);
                            fileOutputStream.close();
                            Uri d15 = FileProvider.d(context, context.getApplicationContext().getPackageName() + ".flutter.printing", file2);
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("application/pdf");
                            intent.putExtra("android.intent.extra.STREAM", d15);
                            intent.addFlags(1);
                            intent.putExtra("android.intent.extra.SUBJECT", str6);
                            intent.putExtra("android.intent.extra.TEXT", str7);
                            intent.putExtra("android.intent.extra.EMAIL", arrayList2 != null ? (String[]) arrayList2.toArray(new String[0]) : null);
                            Intent createChooser = Intent.createChooser(intent, null);
                            Iterator<ResolveInfo> it2 = context.getPackageManager().queryIntentActivities(createChooser, 65536).iterator();
                            while (it2.hasNext()) {
                                context.grantUriPermission(it2.next().activityInfo.packageName, d15, 3);
                            }
                            context.startActivity(createChooser);
                            file2.deleteOnExit();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                        ((Y6.i) qVar).c(1);
                        return;
                    case 3:
                        byte[] bArr2 = (byte[]) oVar.a("doc");
                        ArrayList arrayList3 = (ArrayList) oVar.a("pages");
                        Double d16 = (Double) oVar.a("scale");
                        final c8.f fVar3 = new c8.f(context, this, ((Integer) oVar.a("job")).intValue());
                        Thread thread = new Thread(new A6.k(fVar3, bArr2, arrayList3, d16, 5));
                        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: c8.b
                            @Override // java.lang.Thread.UncaughtExceptionHandler
                            public final void uncaughtException(Thread thread2, Throwable th) {
                                new Handler(Looper.getMainLooper()).post(new d(f.this, th.getMessage(), 1));
                            }
                        });
                        thread.start();
                        ((Y6.i) qVar).c(1);
                        return;
                    case 4:
                        PrintManager printManager2 = c8.f.f9869h;
                        HashMap hashMap = new HashMap();
                        hashMap.put("directPrint", Boolean.FALSE);
                        Boolean bool = Boolean.TRUE;
                        hashMap.put("dynamicLayout", bool);
                        hashMap.put("canPrint", bool);
                        hashMap.put("canShare", bool);
                        hashMap.put("canRaster", bool);
                        ((Y6.i) qVar).c(hashMap);
                        return;
                    case 5:
                        new c8.f(context, this, ((Integer) oVar.a("job")).intValue()).a(null);
                        ((Y6.i) qVar).c(1);
                        return;
                    default:
                        ((Y6.i) qVar).b();
                        return;
                }
            default:
                String str8 = oVar.f8214a;
                str8.getClass();
                Context context3 = (Context) this.f9451b;
                C0970b c0970b = (C0970b) this.f9452c;
                Object obj = oVar.f8215b;
                switch (str8.hashCode()) {
                    case -1544053025:
                        if (str8.equals("checkServiceStatus")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case -1017315255:
                        if (str8.equals("shouldShowRequestPermissionRationale")) {
                            c3 = 1;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case -576207927:
                        if (str8.equals("checkPermissionStatus")) {
                            c3 = 2;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 347240634:
                        if (str8.equals("openAppSettings")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 1669188213:
                        if (str8.equals("requestPermissions")) {
                            c3 = 4;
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
                        int parseInt = Integer.parseInt(obj.toString());
                        if (context3 == null) {
                            Log.d("permissions_handler", "Context cannot be null.");
                            ((Y6.i) qVar).a(null, "PermissionHandler.ServiceManager", "Android context cannot be null.");
                            return;
                        }
                        if (parseInt == 3 || parseInt == 4 || parseInt == 5) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                LocationManager locationManager = (LocationManager) context3.getSystemService(LocationManager.class);
                                if (locationManager != null) {
                                    isLocationEnabled = locationManager.isLocationEnabled();
                                    i9 = isLocationEnabled;
                                }
                                i9 = 0;
                            } else {
                                try {
                                    if (Settings.Secure.getInt(context3.getContentResolver(), "location_mode") != 0) {
                                        i9 = 1;
                                    }
                                } catch (Settings.SettingNotFoundException e10) {
                                    e10.printStackTrace();
                                }
                                i9 = 0;
                            }
                            ((Y6.i) qVar).c(Integer.valueOf(i9));
                            return;
                        }
                        if (parseInt == 21) {
                            ((Y6.i) qVar).c(Integer.valueOf(((BluetoothManager) context3.getSystemService("bluetooth")).getAdapter().isEnabled() ? 1 : 0));
                            return;
                        }
                        if (parseInt != 8) {
                            if (parseInt == 16) {
                                ((Y6.i) qVar).c(1);
                                return;
                            } else {
                                ((Y6.i) qVar).c(2);
                                return;
                            }
                        }
                        PackageManager packageManager = context3.getPackageManager();
                        if (!packageManager.hasSystemFeature("android.hardware.telephony")) {
                            ((Y6.i) qVar).c(2);
                            return;
                        }
                        TelephonyManager telephonyManager = (TelephonyManager) context3.getSystemService("phone");
                        if (telephonyManager == null || telephonyManager.getPhoneType() == 0) {
                            ((Y6.i) qVar).c(2);
                            return;
                        }
                        Intent intent2 = new Intent("android.intent.action.CALL");
                        intent2.setData(Uri.parse("tel:123123"));
                        if (Build.VERSION.SDK_INT >= 33) {
                            of = PackageManager.ResolveInfoFlags.of(0L);
                            queryIntentActivities = packageManager.queryIntentActivities(intent2, of);
                        } else {
                            queryIntentActivities = packageManager.queryIntentActivities(intent2, 0);
                        }
                        if (queryIntentActivities.isEmpty()) {
                            ((Y6.i) qVar).c(2);
                            return;
                        } else if (telephonyManager.getSimState() != 5) {
                            ((Y6.i) qVar).c(0);
                            return;
                        } else {
                            ((Y6.i) qVar).c(1);
                            return;
                        }
                    case 1:
                        int parseInt2 = Integer.parseInt(obj.toString());
                        AbstractActivityC0918A abstractActivityC0918A = c0970b.f14031c;
                        if (abstractActivityC0918A == null) {
                            Log.d("permissions_handler", "Unable to detect current Activity.");
                            ((Y6.i) qVar).a(null, "PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
                            return;
                        }
                        ArrayList K8 = D3.c.K(abstractActivityC0918A, parseInt2);
                        if (K8 == null) {
                            Log.d("permissions_handler", "No android specific permissions needed for: " + parseInt2);
                            ((Y6.i) qVar).c(Boolean.FALSE);
                            return;
                        }
                        if (!K8.isEmpty()) {
                            ((Y6.i) qVar).c(Boolean.valueOf(AbstractC0053b.f(c0970b.f14031c, (String) K8.get(0))));
                            return;
                        }
                        Log.d("permissions_handler", "No permissions found in manifest for: " + parseInt2 + " no need to show request rationale");
                        ((Y6.i) qVar).c(Boolean.FALSE);
                        return;
                    case 2:
                        ((Y6.i) qVar).c(Integer.valueOf(c0970b.a(Integer.parseInt(obj.toString()))));
                        return;
                    case 3:
                        if (context3 == null) {
                            Log.d("permissions_handler", "Context cannot be null.");
                            ((Y6.i) qVar).a(null, "PermissionHandler.AppSettingsManager", "Android context cannot be null.");
                            return;
                        }
                        try {
                            Intent intent3 = new Intent();
                            intent3.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                            intent3.addCategory("android.intent.category.DEFAULT");
                            intent3.setData(Uri.parse("package:" + context3.getPackageName()));
                            intent3.addFlags(268435456);
                            intent3.addFlags(1073741824);
                            intent3.addFlags(8388608);
                            context3.startActivity(intent3);
                            ((Y6.i) qVar).c(Boolean.TRUE);
                            return;
                        } catch (Exception unused) {
                            ((Y6.i) qVar).c(Boolean.FALSE);
                            return;
                        }
                    case 4:
                        List<Integer> list = (List) obj;
                        Y6.i iVar = (Y6.i) qVar;
                        Y6.e eVar = new Y6.e(iVar);
                        if (c0970b.f14032d > 0) {
                            iVar.a(null, "PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).");
                            return;
                        }
                        if (c0970b.f14031c == null) {
                            Log.d("permissions_handler", "Unable to detect current Activity.");
                            iVar.a(null, "PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
                            return;
                        }
                        c0970b.f14030b = eVar;
                        c0970b.f14033e = new HashMap();
                        c0970b.f14032d = 0;
                        ArrayList arrayList4 = new ArrayList();
                        for (Integer num : list) {
                            if (c0970b.a(num.intValue()) != 1) {
                                ArrayList K9 = D3.c.K(c0970b.f14031c, num.intValue());
                                if (K9 != null && !K9.isEmpty()) {
                                    int i10 = Build.VERSION.SDK_INT;
                                    if (num.intValue() == 16) {
                                        c0970b.c(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                                    } else if (i10 >= 30 && num.intValue() == 22) {
                                        c0970b.c(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                                    } else if (num.intValue() == 23) {
                                        c0970b.c(211, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                                    } else if (i10 >= 26 && num.intValue() == 24) {
                                        c0970b.c(212, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                                    } else if (num.intValue() == 27) {
                                        c0970b.c(213, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                                    } else if (i10 >= 31 && num.intValue() == 34) {
                                        c0970b.c(214, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                                    } else if (num.intValue() != 37 && num.intValue() != 0) {
                                        arrayList4.addAll(K9);
                                        c0970b.f14032d = K9.size() + c0970b.f14032d;
                                    } else if (c0970b.b()) {
                                        arrayList4.add("android.permission.WRITE_CALENDAR");
                                        arrayList4.add("android.permission.READ_CALENDAR");
                                        c0970b.f14032d += 2;
                                    } else {
                                        c0970b.f14033e.put(num, 0);
                                    }
                                } else if (!c0970b.f14033e.containsKey(num)) {
                                    c0970b.f14033e.put(num, 0);
                                    if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                                        c0970b.f14033e.put(num, 0);
                                    } else {
                                        c0970b.f14033e.put(num, 2);
                                    }
                                }
                            } else if (!c0970b.f14033e.containsKey(num)) {
                                c0970b.f14033e.put(num, 1);
                            }
                        }
                        if (arrayList4.size() > 0) {
                            AbstractC0053b.e(c0970b.f14031c, (String[]) arrayList4.toArray(new String[0]), 24);
                        }
                        Y6.e eVar2 = c0970b.f14030b;
                        if (eVar2 == null || c0970b.f14032d != 0) {
                            return;
                        }
                        eVar2.f8063a.c(c0970b.f14033e);
                        return;
                    default:
                        ((Y6.i) qVar).b();
                        return;
                }
        }
    }

    @Override // Y6.h
    public void p(Y6.g gVar, Y6.e eVar) {
        if (((io.flutter.plugin.platform.o) this.f9452c).k(gVar.f8066a) != null) {
            return;
        }
        ((io.flutter.plugin.platform.p) this.f9451b).f12829J.p(gVar, eVar);
    }

    @Override // Y6.h
    public void q(int i9) {
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f9452c;
        if (oVar.k(i9) != null) {
            oVar.f12805C.q(i9);
        } else {
            ((io.flutter.plugin.platform.p) this.f9451b).f12829J.q(i9);
        }
    }

    @Override // Y6.h
    public void r(Y6.d dVar) {
        io.flutter.plugin.platform.o oVar = (io.flutter.plugin.platform.o) this.f9452c;
        if (oVar.k(dVar.f8049a) != null) {
            oVar.f12805C.r(dVar);
        } else {
            ((io.flutter.plugin.platform.p) this.f9451b).f12829J.r(dVar);
        }
    }

    public void s(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(length + 1 + valueOf.length());
        sb.append(str);
        sb.append("=");
        sb.append(valueOf);
        ((ArrayList) this.f9451b).add(sb.toString());
    }

    public s t(o5.c cVar, C0978a c0978a) {
        M m = (M) this.f9451b;
        m.getClass();
        C0764g v9 = ((C0764g) this.f9452c).v(cVar);
        s A8 = ((C0759b) m.f12161a).A(v9);
        if (A8 != null) {
            return A8;
        }
        if (c0978a.a(cVar)) {
            return ((C0759b) m.f12161a).x(v9).v(c0978a.f14161a.f14685a.r(cVar));
        }
        return null;
    }

    public String toString() {
        switch (this.f9450a) {
            case 5:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.f9452c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.f9451b;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    sb.append((String) arrayList.get(i9));
                    if (i9 < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return ((HashMap) this.f9451b).toString();
            default:
                return super.toString();
        }
    }

    public s u(s sVar) {
        M m = (M) this.f9451b;
        m.getClass();
        s sVar2 = o5.k.f14683e;
        C0759b c0759b = (C0759b) m.f12161a;
        C0764g c0764g = (C0764g) this.f9452c;
        s<o5.q> A8 = c0759b.A(c0764g);
        if (A8 != null) {
            if (!A8.o()) {
                for (o5.q qVar : A8) {
                    sVar2 = sVar2.l(qVar.f14694a, qVar.f14695b);
                }
            }
            return sVar2;
        }
        C0759b x8 = ((C0759b) m.f12161a).x(c0764g);
        Iterator it = sVar.iterator();
        while (it.hasNext()) {
            o5.q qVar2 = (o5.q) it.next();
            sVar2 = sVar2.l(qVar2.f14694a, x8.x(new C0764g(qVar2.f14694a)).v(qVar2.f14695b));
        }
        ArrayList arrayList = new ArrayList();
        C0869g c0869g = x8.f12170a;
        Object obj = c0869g.f13393a;
        if (obj != null) {
            for (o5.q qVar3 : (s) obj) {
                arrayList.add(new o5.q(qVar3.f14694a, qVar3.f14695b));
            }
        } else {
            for (Map.Entry entry : c0869g.f13394b) {
                C0869g c0869g2 = (C0869g) entry.getValue();
                if (c0869g2.f13393a != null) {
                    arrayList.add(new o5.q((o5.c) entry.getKey(), (s) c0869g2.f13393a));
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            o5.q qVar4 = (o5.q) it2.next();
            sVar2 = sVar2.l(qVar4.f14694a, qVar4.f14695b);
        }
        return sVar2;
    }

    public s v(C0764g c0764g, s sVar, s sVar2) {
        M m = (M) this.f9451b;
        m.getClass();
        AbstractC0876n.b("Either existingEventSnap or existingServerSnap must exist", (sVar == null && sVar2 == null) ? false : true);
        C0764g k2 = ((C0764g) this.f9452c).k(c0764g);
        if (((C0759b) m.f12161a).A(k2) != null) {
            return null;
        }
        C0759b x8 = ((C0759b) m.f12161a).x(k2);
        return x8.f12170a.isEmpty() ? sVar2.m(c0764g) : x8.v(sVar2.m(c0764g));
    }

    public void x(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.x(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void y(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        C0930M c0930m = (C0930M) this.f9451b;
        AbstractActivityC0918A abstractActivityC0918A = c0930m.f13790w.f14014c;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0930m.f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.y(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public void z(AbstractComponentCallbacksC0965x f9, boolean z8) {
        kotlin.jvm.internal.k.f(f9, "f");
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0930M) this.f9451b).f13792y;
        if (abstractComponentCallbacksC0965x != null) {
            abstractComponentCallbacksC0965x.s().f13782o.z(f9, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.f9452c).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
            if (!z8) {
                throw null;
            }
            throw null;
        }
    }

    public /* synthetic */ m(int i9, Object obj, Object obj2, boolean z8) {
        this.f9450a = i9;
        this.f9452c = obj;
        this.f9451b = obj2;
    }

    public /* synthetic */ m(int i9, boolean z8) {
        this.f9450a = i9;
    }

    public m(Context context) {
        this.f9450a = 6;
        D.g(context);
        Resources resources = context.getResources();
        this.f9451b = resources;
        this.f9452c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    public /* synthetic */ m(Object obj) {
        this.f9450a = 5;
        this.f9452c = obj;
        this.f9451b = new ArrayList();
    }

    public m(int i9) {
        this.f9450a = i9;
        switch (i9) {
            case 8:
                this.f9451b = new HashMap();
                this.f9452c = new HashMap();
                break;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                final R2.x a2 = R2.x.a();
                this.f9451b = a2;
                C0081h c0081h = new C0081h();
                final L6.c cVar = new L6.c(c0081h);
                this.f9452c = cVar;
                int d4 = B2.v.d(1);
                InterfaceC0080g interfaceC0080g = new InterfaceC0080g() { // from class: R2.t
                    @Override // J2.InterfaceC0080g
                    public final void a(Intent intent, int i10) {
                        x.this.c(i10, intent, cVar);
                    }
                };
                c0081h.f3557a.put(Integer.valueOf(d4), interfaceC0080g);
                break;
            case 28:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.f9451b = byteArrayOutputStream;
                this.f9452c = new DataOutputStream(byteArrayOutputStream);
                break;
            default:
                C1287f c1287f = C1287f.f16542d;
                this.f9451b = new SparseIntArray();
                this.f9452c = c1287f;
                break;
        }
    }

    public m(InterfaceC0450b interfaceC0450b, L5.c cVar) {
        this.f9450a = 2;
        this.f9451b = interfaceC0450b;
        this.f9452c = cVar;
        cVar.f4340a = new C0363a(this, 1);
    }

    public m(Z6.r rVar) {
        this.f9450a = 19;
        this.f9451b = new TaskCompletionSource();
        this.f9452c = rVar;
    }

    public m(Context context, Y7.b bVar, C0970b c0970b, C0355g c0355g) {
        this.f9450a = 29;
        this.f9451b = context;
        this.f9452c = c0970b;
    }

    public m(C0930M fragmentManager) {
        this.f9450a = 27;
        kotlin.jvm.internal.k.f(fragmentManager, "fragmentManager");
        this.f9451b = fragmentManager;
        this.f9452c = new CopyOnWriteArrayList();
    }

    public m(View view, InputMethodManager inputMethodManager, E0.x xVar) {
        this.f9450a = 22;
        if (Build.VERSION.SDK_INT >= 33) {
            view.setAutoHandwritingEnabled(false);
        }
        this.f9452c = view;
        this.f9451b = inputMethodManager;
        xVar.f2012b = this;
    }

    public m(C0446a c0446a) {
        this.f9450a = 1;
        this.f9451b = c0446a;
        ArrayList arrayList = new ArrayList();
        this.f9452c = arrayList;
        arrayList.add(new C0447b(c0446a, new int[]{1}));
    }

    public m(Z5.b bVar) {
        this.f9450a = 12;
        this.f9451b = bVar;
        this.f9452c = new E.f(bVar);
    }

    public m(com.google.crypto.tink.internal.q qVar) {
        this.f9450a = 8;
        this.f9451b = new HashMap(qVar.f10774a);
        this.f9452c = new HashMap(qVar.f10775b);
    }

    public m(e5.x xVar, p5.c cVar) {
        this.f9450a = 11;
        this.f9452c = xVar;
        this.f9451b = cVar;
        cVar.f14951c = this;
    }

    public m(Animation animation) {
        this.f9450a = 26;
        this.f9451b = animation;
        this.f9452c = null;
    }

    public m(Animator animator) {
        this.f9450a = 26;
        this.f9451b = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9452c = animatorSet;
        animatorSet.play(animator);
    }

    public m(EditText editText) {
        this.f9450a = 21;
        this.f9451b = editText;
        C0803i c0803i = new C0803i(editText);
        this.f9452c = c0803i;
        editText.addTextChangedListener(c0803i);
        if (C0795a.f12419b == null) {
            synchronized (C0795a.f12418a) {
                try {
                    if (C0795a.f12419b == null) {
                        C0795a c0795a = new C0795a();
                        try {
                            C0795a.f12420c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C0795a.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C0795a.f12419b = c0795a;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C0795a.f12419b);
    }
}
