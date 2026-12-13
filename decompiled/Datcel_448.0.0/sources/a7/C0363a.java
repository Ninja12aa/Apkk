package a7;

import A6.e;
import C0.C0010c;
import D2.p;
import D6.i;
import J5.B;
import L0.w;
import O6.v;
import T7.s;
import Z6.f;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MenuItem;
import android.view.PointerIcon;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC0408t;
import b6.C0446a;
import b6.C0448c;
import b7.C0449a;
import b7.InterfaceC0450b;
import c0.AbstractC0495h0;
import c0.C0478Y;
import c0.C0481a0;
import c0.C0484c;
import c0.C0497i0;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.gson.internal.k;
import com.linn.datcel.R;
import d6.C0657a;
import e5.InterfaceC0682a;
import g5.C0759b;
import g5.C0764g;
import g5.C0771n;
import g5.G;
import j5.C0869g;
import j5.InterfaceC0868f;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0922E;
import l0.C0926I;
import l0.C0930M;
import l0.DialogInterfaceOnCancelListenerC0958q;
import l5.g;
import o4.C1033c;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import p.j;
import p.l;
import p.n;
import p4.c;
import q.C1120k;
import q.G0;
import q.InterfaceC1128o;
import q6.AbstractC1167a;
import q6.AbstractC1168b;
import q6.C1169c;
import q6.C1171e;
import q6.C1172f;
import q6.EnumC1170d;
import r2.AbstractC1195i;
import r6.C1211a;
import r7.m;
import t.AbstractC1248A;

/* renamed from: a7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0363a implements InterfaceC0868f, k, InterfaceC0682a, G, C, h.b, c, G0, j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8460a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8461b;

    public /* synthetic */ C0363a(int i9, boolean z8) {
        this.f8460a = i9;
    }

    public static C0363a m(f messenger, String instanceName) {
        g gVar = new g();
        Y6.f fVar = new Y6.f(gVar, 25);
        kotlin.jvm.internal.k.f(messenger, "messenger");
        kotlin.jvm.internal.k.f(instanceName, "instanceName");
        new Z6.j(messenger, instanceName.length() > 0 ? "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents.".concat(instanceName) : "dev.flutter.pigeon.video_player_android.VideoEventChannel.videoEvents", m.f15792a).a(new e(fVar, 2));
        return new C0363a(gVar, 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if (r7.f9634a > r3.f9634a) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A(AbstractC0495h0 newState) {
        s sVar;
        Object obj;
        Object obj2;
        kotlin.jvm.internal.k.f(newState, "newState");
        do {
            sVar = (s) this.f8461b;
            sVar.getClass();
            obj = U7.k.f6868a;
            Object obj3 = s.f6607e.get(sVar);
            obj2 = obj3;
            if (obj3 == obj) {
                obj2 = null;
            }
            AbstractC0495h0 abstractC0495h0 = (AbstractC0495h0) obj2;
            if (!(abstractC0495h0 instanceof C0481a0 ? true : kotlin.jvm.internal.k.a(abstractC0495h0, C0497i0.f9639b))) {
                if (!(abstractC0495h0 instanceof C0484c)) {
                    if (!(abstractC0495h0 instanceof C0478Y)) {
                        throw new B6.b();
                    }
                }
                if (obj2 == null) {
                    obj2 = obj;
                }
                if (abstractC0495h0 != null) {
                    obj = abstractC0495h0;
                }
            }
            abstractC0495h0 = newState;
            if (obj2 == null) {
            }
            if (abstractC0495h0 != null) {
            }
        } while (!sVar.b(obj2, obj));
    }

    @Override // g5.G
    public void a(String str) {
        C0771n c0771n = (C0771n) this.f8461b;
        c0771n.f12235i.t("App check token changed, triggering app check token refresh", null, new Object[0]);
        e5.s sVar = c0771n.f12229c;
        sVar.f11654y.t("App check token refreshed.", null, new Object[0]);
        sVar.f11648s = str;
        if (sVar.a()) {
            if (str != null) {
                sVar.i(false);
                return;
            }
            AbstractC1195i.k(sVar.a(), "Must be connected to send unauth.", new Object[0]);
            AbstractC1195i.k(sVar.f11648s == null, "App check token must not be set.", new Object[0]);
            sVar.o("unappcheck", false, Collections.EMPTY_MAP, null);
        }
    }

    @Override // h.b
    public void b(Object obj) {
        Map map = (Map) obj;
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            iArr[i9] = ((Boolean) arrayList.get(i9)).booleanValue() ? 0 : -1;
        }
        C0930M c0930m = (C0930M) this.f8461b;
        C0926I c0926i = (C0926I) c0930m.f13760F.pollFirst();
        if (c0926i == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = c0926i.f13750a;
        AbstractComponentCallbacksC0965x i10 = c0930m.f13772c.i(str);
        if (i10 != null) {
            i10.K(c0926i.f13751b, strArr, iArr);
            return;
        }
        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
    }

    @Override // p.j
    public void c(l lVar) {
        switch (this.f8460a) {
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                C0363a c0363a = ((ActionMenuView) this.f8461b).f8646H;
                if (c0363a != null) {
                    c0363a.c(lVar);
                    break;
                }
                break;
            default:
                Toolbar toolbar = (Toolbar) this.f8461b;
                C1120k c1120k = toolbar.f8735a.f8645G;
                if (c1120k == null || !c1120k.f()) {
                    Iterator it = ((CopyOnWriteArrayList) toolbar.f8731T.f14913c).iterator();
                    while (it.hasNext()) {
                        ((C0922E) it.next()).f13745a.t();
                    }
                    break;
                }
                break;
        }
    }

    @Override // q.G0
    public void d(l lVar, n nVar) {
        ((p.f) this.f8461b).f14791f.removeCallbacksAndMessages(lVar);
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        switch (this.f8460a) {
            case 3:
                Integer num = (Integer) obj2;
                return Integer.valueOf(((C0869g) this.f8461b).w(c0764g) == null ? num.intValue() + 1 : num.intValue());
            default:
                return ((C0759b) obj2).i(((C0764g) this.f8461b).k(c0764g), (o5.s) obj);
        }
    }

    @Override // e5.InterfaceC0682a
    public void f(String str) {
        ((TaskCompletionSource) this.f8461b).setResult(str);
    }

    @Override // p.j
    public boolean g(l lVar, MenuItem menuItem) {
        switch (this.f8460a) {
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                InterfaceC1128o interfaceC1128o = ((ActionMenuView) this.f8461b).f8651M;
                if (interfaceC1128o != null) {
                    Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((Y6.f) interfaceC1128o).f8065b).f8731T.f14913c).iterator();
                    while (it.hasNext()) {
                        if (((C0922E) it.next()).f13745a.p()) {
                            break;
                        }
                    }
                    break;
                }
                break;
            default:
                ((Toolbar) this.f8461b).getClass();
                break;
        }
        return false;
    }

    public void h(String str) {
        b5.m mVar = (b5.m) this.f8461b;
        InterfaceC0450b interfaceC0450b = (InterfaceC0450b) mVar.f9451b;
        C0449a c0449a = b5.m.f9449d;
        Integer valueOf = Integer.valueOf(PipesIterator.DEFAULT_QUEUE_SIZE);
        if (c0449a == null) {
            C0449a c0449a2 = new C0449a();
            c0449a2.put(MimeTypesReaderMetKeys.ALIAS_TAG, 1010);
            c0449a2.put("allScroll", 1013);
            c0449a2.put("basic", valueOf);
            c0449a2.put("cell", 1006);
            c0449a2.put("click", 1002);
            c0449a2.put("contextMenu", 1001);
            c0449a2.put("copy", 1011);
            c0449a2.put("forbidden", 1012);
            c0449a2.put("grab", 1020);
            c0449a2.put("grabbing", 1021);
            c0449a2.put("help", 1003);
            c0449a2.put("move", 1013);
            c0449a2.put("none", 0);
            c0449a2.put("noDrop", 1012);
            c0449a2.put("precise", 1007);
            c0449a2.put("text", 1008);
            c0449a2.put("resizeColumn", 1014);
            c0449a2.put("resizeDown", 1015);
            c0449a2.put("resizeUpLeft", 1016);
            c0449a2.put("resizeDownRight", 1017);
            c0449a2.put("resizeLeft", 1014);
            c0449a2.put("resizeLeftRight", 1014);
            c0449a2.put("resizeRight", 1014);
            c0449a2.put("resizeRow", 1015);
            c0449a2.put("resizeUp", 1015);
            c0449a2.put("resizeUpDown", 1015);
            c0449a2.put("resizeUpLeft", 1017);
            c0449a2.put("resizeUpRight", 1016);
            c0449a2.put("resizeUpLeftDownRight", 1017);
            c0449a2.put("resizeUpRightDownLeft", 1016);
            c0449a2.put("verticalText", 1009);
            c0449a2.put("wait", 1004);
            c0449a2.put("zoomIn", 1018);
            c0449a2.put("zoomOut", 1019);
            b5.m.f9449d = c0449a2;
        }
        interfaceC0450b.setPointerIcon(PointerIcon.getSystemIcon(((v) ((InterfaceC0450b) mVar.f9451b)).getContext(), ((Integer) b5.m.f9449d.getOrDefault(str, valueOf)).intValue()));
    }

    public void i(int i9, boolean z8) {
        p pVar = (p) this.f8461b;
        if (z8) {
            pVar.a(i9);
        } else {
            pVar.getClass();
        }
    }

    @Override // e5.InterfaceC0682a
    public void j(String str) {
        ((TaskCompletionSource) this.f8461b).setException(new Exception(str));
    }

    @Override // com.google.gson.internal.k
    public Object k() {
        switch (this.f8460a) {
            case 5:
                Type type = (Type) this.f8461b;
                if (!(type instanceof ParameterizedType)) {
                    throw new com.google.gson.f("Invalid EnumSet type: " + type.toString());
                }
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new com.google.gson.f("Invalid EnumSet type: " + type.toString());
            default:
                Constructor constructor = (Constructor) this.f8461b;
                try {
                    return constructor.newInstance(new Object[0]);
                } catch (IllegalAccessException e9) {
                    t2.c cVar = S5.c.f6291a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e9);
                } catch (InstantiationException e10) {
                    throw new RuntimeException("Failed to invoke constructor '" + S5.c.b(constructor) + "' with no args", e10);
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException("Failed to invoke constructor '" + S5.c.b(constructor) + "' with no args", e11.getCause());
                }
        }
    }

    public void l(String str) {
        byte[] bArr;
        if (str.equals(StringUtils.EMPTY)) {
            return;
        }
        try {
            bArr = str.getBytes("GB18030");
        } catch (UnsupportedEncodingException e9) {
            e9.printStackTrace();
            bArr = null;
        }
        for (byte b9 : bArr) {
            ((Vector) this.f8461b).add(Byte.valueOf(b9));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0042, code lost:
    
        if (r1 == 1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0048, code lost:
    
        if (r1 == 3) goto L23;
     */
    @Override // androidx.lifecycle.C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(Object obj) {
        switch (this.f8460a) {
            case 15:
                if (((InterfaceC0408t) obj) != null) {
                    DialogInterfaceOnCancelListenerC0958q dialogInterfaceOnCancelListenerC0958q = (DialogInterfaceOnCancelListenerC0958q) this.f8461b;
                    if (dialogInterfaceOnCancelListenerC0958q.f13936r0) {
                        View V4 = dialogInterfaceOnCancelListenerC0958q.V();
                        if (V4.getParent() != null) {
                            throw new IllegalStateException("DialogFragment can not be attached to a container view");
                        }
                        if (dialogInterfaceOnCancelListenerC0958q.f13940v0 != null) {
                            if (C0930M.J(3)) {
                                Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + dialogInterfaceOnCancelListenerC0958q.f13940v0);
                            }
                            dialogInterfaceOnCancelListenerC0958q.f13940v0.setContentView(V4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                Integer num = (Integer) obj;
                t.C c3 = (t.C) this.f8461b;
                Handler handler = c3.f16074A0;
                C6.c cVar = c3.f16075B0;
                handler.removeCallbacks(cVar);
                int intValue = num.intValue();
                if (c3.f16079F0 != null) {
                    int i9 = c3.f16076C0.f16120w;
                    Context q4 = c3.q();
                    Drawable drawable = null;
                    if (q4 == null) {
                        Log.w("FingerprintFragment", "Unable to get asset. Context is null.");
                    } else {
                        int i10 = R.drawable.fingerprint_dialog_fp_icon;
                        if (i9 != 0 || intValue != 1) {
                            if (i9 != 1 || intValue != 2) {
                                if (i9 == 2) {
                                }
                                if (i9 == 1) {
                                    break;
                                }
                            } else {
                                i10 = 2131230897;
                            }
                        }
                        drawable = q4.getDrawable(i10);
                    }
                    if (drawable != null) {
                        c3.f16079F0.setImageDrawable(drawable);
                        if ((i9 != 0 || intValue != 1) && ((i9 == 1 && intValue == 2) || (i9 == 2 && intValue == 1))) {
                            AbstractC1248A.a(drawable);
                        }
                        c3.f16076C0.f16120w = intValue;
                    }
                }
                int intValue2 = num.intValue();
                TextView textView = c3.f16080G0;
                if (textView != null) {
                    textView.setTextColor(intValue2 == 2 ? c3.f16077D0 : c3.f16078E0);
                }
                c3.f16074A0.postDelayed(cVar, 2000L);
                return;
        }
    }

    @Override // q.G0
    public void o(l lVar, n nVar) {
        p.f fVar = (p.f) this.f8461b;
        fVar.f14791f.removeCallbacksAndMessages(null);
        ArrayList arrayList = fVar.f14793u;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (lVar == ((p.e) arrayList.get(i9)).f14772b) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 == -1) {
            return;
        }
        int i10 = i9 + 1;
        fVar.f14791f.postAtTime(new D6.n(this, i10 < arrayList.size() ? (p.e) arrayList.get(i10) : null, nVar, lVar, 5), lVar, SystemClock.uptimeMillis() + 200);
    }

    public float p(r6.c cVar, r6.c cVar2) {
        int i9 = (int) cVar.f7104a;
        int i10 = (int) cVar.f7105b;
        int i11 = (int) cVar2.f7104a;
        int i12 = (int) cVar2.f7105b;
        float z8 = z(i9, i10, i11, i12);
        float z9 = z((int) cVar2.f7104a, i12, (int) cVar.f7104a, i10);
        return Float.isNaN(z8) ? z9 / 7.0f : Float.isNaN(z9) ? z8 / 7.0f : (z8 + z9) / 14.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x036f, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ca A[LOOP:21: B:147:0x023c->B:179:0x03ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0397 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i q(C0010c c0010c, EnumMap enumMap) {
        int i9;
        int i10;
        int f9;
        EnumC1170d enumC1170d;
        ArrayList arrayList;
        int i11;
        int i12;
        String str;
        int f10;
        int i13;
        int i14 = 1;
        C1172f o8 = c0010c.o();
        int i15 = c0010c.n().f15613a;
        C1169c n2 = c0010c.n();
        C1172f o9 = c0010c.o();
        int i16 = B.j.e(8)[n2.f15614b];
        Z5.b bVar = (Z5.b) c0010c.f819b;
        int i17 = 0;
        int i18 = 0;
        int i19 = -1;
        while (true) {
            i9 = bVar.f8178b;
            if (i18 >= i9) {
                break;
            }
            for (int i20 = 0; i20 < i9; i20++) {
                if (AbstractC1168b.a(i16, i18, i20)) {
                    bVar.a(i20, i18);
                }
            }
            i18++;
        }
        int i21 = o9.f15630a * 4;
        int i22 = i21 + 17;
        Z5.b bVar2 = new Z5.b(i22, i22);
        bVar2.g(0, 0, 9, 9);
        int i23 = i21 + 9;
        bVar2.g(i23, 0, 8, 9);
        bVar2.g(0, i23, 9, 8);
        int[] iArr = o9.f15631b;
        int length = iArr.length;
        int i24 = 0;
        while (i24 < length) {
            int i25 = iArr[i24] - 2;
            for (int i26 = i17; i26 < length; i26++) {
                if ((i24 != 0 || (i26 != 0 && i26 != length - 1)) && (i24 != length - 1 || i26 != 0)) {
                    bVar2.g(iArr[i26] - 2, i25, 5, 5);
                }
            }
            i24++;
            i17 = 0;
        }
        int i27 = 2;
        int i28 = 6;
        bVar2.g(6, 9, 1, i21);
        bVar2.g(9, 6, i21, 1);
        if (o9.f15630a > 6) {
            int i29 = i21 + 6;
            bVar2.g(i29, 0, 3, 6);
            bVar2.g(0, i29, 6, 3);
        }
        int i30 = o9.f15633d;
        byte[] bArr = new byte[i30];
        int i31 = i9 - 1;
        int i32 = i31;
        boolean z8 = true;
        int i33 = 0;
        int i34 = 0;
        int i35 = 0;
        while (i32 > 0) {
            if (i32 == i28) {
                i32--;
            }
            int i36 = i35;
            int i37 = i34;
            int i38 = i33;
            int i39 = 0;
            while (i39 < i9) {
                int i40 = z8 ? i31 - i39 : i39;
                int i41 = i36;
                int i42 = i37;
                int i43 = i38;
                int i44 = 0;
                for (int i45 = i27; i44 < i45; i45 = 2) {
                    int i46 = i32 - i44;
                    if (bVar2.b(i46, i40)) {
                        i13 = i14;
                    } else {
                        int i47 = i42 + 1;
                        int i48 = i41 << 1;
                        int i49 = bVar.b(i46, i40) ? i48 | 1 : i48;
                        i13 = i14;
                        if (i47 == 8) {
                            bArr[i43] = (byte) i49;
                            i43++;
                            i42 = 0;
                            i41 = 0;
                        } else {
                            i41 = i49;
                            i42 = i47;
                        }
                    }
                    i44++;
                    i14 = i13;
                }
                i39++;
                i38 = i43;
                i37 = i42;
                i36 = i41;
                i27 = 2;
            }
            z8 = !z8;
            i32 -= 2;
            i33 = i38;
            i34 = i37;
            i35 = i36;
            i28 = 6;
            i27 = 2;
        }
        int i50 = i14;
        if (i33 != i30) {
            throw V5.e.a();
        }
        if (i30 != o8.f15633d) {
            throw new IllegalArgumentException();
        }
        w wVar = o8.f15632c[B.j.d(i15)];
        D0.j[] jVarArr = (D0.j[]) wVar.f4274b;
        int i51 = 0;
        for (D0.j jVar : jVarArr) {
            i51 += jVar.f1282b;
        }
        C0657a[] c0657aArr = new C0657a[i51];
        int length2 = jVarArr.length;
        int i52 = 0;
        int i53 = 0;
        while (true) {
            i10 = wVar.f4273a;
            if (i52 >= length2) {
                break;
            }
            D0.j jVar2 = jVarArr[i52];
            int i54 = i53;
            int i55 = 0;
            while (i55 < jVar2.f1282b) {
                int i56 = jVar2.f1283c;
                c0657aArr[i54] = new C0657a(new byte[i10 + i56], i56);
                i55++;
                i54++;
                wVar = wVar;
            }
            i52++;
            i53 = i54;
        }
        int length3 = c0657aArr[0].f11466b.length;
        int i57 = i51 - 1;
        while (i57 >= 0 && c0657aArr[i57].f11466b.length != length3) {
            i57--;
        }
        int i58 = i57 + 1;
        int i59 = length3 - i10;
        int i60 = 0;
        int i61 = 0;
        while (i60 < i59) {
            int i62 = i61;
            int i63 = 0;
            while (i63 < i53) {
                c0657aArr[i63].f11466b[i60] = bArr[i62];
                i63++;
                i62++;
            }
            i60++;
            i61 = i62;
        }
        int i64 = i58;
        while (i64 < i53) {
            c0657aArr[i64].f11466b[i59] = bArr[i61];
            i64++;
            i61++;
        }
        int length4 = c0657aArr[0].f11466b.length;
        while (i59 < length4) {
            int i65 = i61;
            int i66 = 0;
            while (i66 < i53) {
                c0657aArr[i66].f11466b[i66 < i58 ? i59 : i59 + 1] = bArr[i65];
                i66++;
                i65++;
            }
            i59++;
            i61 = i65;
        }
        int i67 = 0;
        for (int i68 = 0; i68 < i51; i68++) {
            i67 += c0657aArr[i68].f11465a;
        }
        byte[] bArr2 = new byte[i67];
        int i69 = 0;
        for (int i70 = 0; i70 < i51; i70++) {
            C0657a c0657a = c0657aArr[i70];
            byte[] bArr3 = c0657a.f11466b;
            int i71 = c0657a.f11465a;
            int length5 = bArr3.length;
            int[] iArr2 = new int[length5];
            for (int i72 = 0; i72 < length5; i72++) {
                iArr2[i72] = bArr3[i72] & ForkServer.ERROR;
            }
            try {
                ((Y6.f) this.f8461b).q(iArr2, bArr3.length - i71);
                for (int i73 = 0; i73 < i71; i73++) {
                    bArr3[i73] = (byte) iArr2[i73];
                }
                int i74 = 0;
                while (i74 < i71) {
                    bArr2[i69] = bArr3[i74];
                    i74++;
                    i69++;
                }
            } catch (C0448c unused) {
                throw V5.b.a();
            }
        }
        char[] cArr = AbstractC1167a.f15610a;
        E.g gVar = new E.g(bArr2);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList2 = new ArrayList(i50);
        boolean z9 = false;
        Z5.c cVar = null;
        int i75 = -1;
        while (true) {
            try {
                int d4 = gVar.d();
                EnumC1170d enumC1170d2 = EnumC1170d.TERMINATOR;
                if (d4 < 4 || (f9 = gVar.f(4)) == 0) {
                    enumC1170d = enumC1170d2;
                } else if (f9 == 1) {
                    enumC1170d = EnumC1170d.NUMERIC;
                } else if (f9 == 2) {
                    enumC1170d = EnumC1170d.ALPHANUMERIC;
                } else if (f9 == 3) {
                    enumC1170d = EnumC1170d.STRUCTURED_APPEND;
                } else if (f9 == 4) {
                    enumC1170d = EnumC1170d.BYTE;
                } else if (f9 == 5) {
                    enumC1170d = EnumC1170d.FNC1_FIRST_POSITION;
                } else if (f9 == 7) {
                    enumC1170d = EnumC1170d.ECI;
                } else if (f9 == 8) {
                    enumC1170d = EnumC1170d.KANJI;
                } else if (f9 == 9) {
                    enumC1170d = EnumC1170d.FNC1_SECOND_POSITION;
                } else {
                    if (f9 != 13) {
                        throw new IllegalArgumentException();
                    }
                    enumC1170d = EnumC1170d.HANZI;
                }
                int ordinal = enumC1170d.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 3) {
                        if (ordinal == 5) {
                            arrayList = arrayList2;
                            int f11 = gVar.f(8);
                            if ((f11 & 128) == 0) {
                                f10 = f11 & 127;
                            } else if ((f11 & 192) == 128) {
                                f10 = ((f11 & 63) << 8) | gVar.f(8);
                            } else {
                                if ((f11 & 224) != 192) {
                                    throw V5.e.a();
                                }
                                f10 = ((f11 & 31) << 16) | gVar.f(16);
                                HashMap hashMap = Z5.c.f8181c;
                                if (f10 < 0 || f10 >= 900) {
                                    break;
                                }
                                cVar = (Z5.c) Z5.c.f8181c.get(Integer.valueOf(f10));
                                if (cVar == null) {
                                    throw V5.e.a();
                                }
                                i12 = i75;
                                i11 = i19;
                            }
                            HashMap hashMap2 = Z5.c.f8181c;
                            if (f10 < 0) {
                                break;
                            }
                            break;
                        }
                        if (ordinal == 7 || ordinal == 8) {
                            arrayList = arrayList2;
                            i12 = i75;
                            i11 = i19;
                            z9 = true;
                        } else {
                            if (ordinal != 9) {
                                int f12 = gVar.f(enumC1170d.a(o8));
                                int ordinal2 = enumC1170d.ordinal();
                                if (ordinal2 == 1) {
                                    arrayList = arrayList2;
                                    AbstractC1167a.e(gVar, sb, f12);
                                } else if (ordinal2 == 2) {
                                    arrayList = arrayList2;
                                    AbstractC1167a.a(gVar, sb, f12, z9);
                                } else if (ordinal2 == 4) {
                                    arrayList = arrayList2;
                                    AbstractC1167a.b(gVar, sb, f12, cVar, arrayList, enumMap);
                                } else {
                                    if (ordinal2 != 6) {
                                        throw V5.e.a();
                                    }
                                    AbstractC1167a.d(gVar, sb, f12);
                                }
                            } else {
                                arrayList = arrayList2;
                                int f13 = gVar.f(4);
                                int f14 = gVar.f(enumC1170d.a(o8));
                                if (f13 == 1) {
                                    AbstractC1167a.c(gVar, sb, f14);
                                }
                            }
                            i12 = i75;
                            i11 = i19;
                        }
                        if (enumC1170d == enumC1170d2) {
                            String sb2 = sb.toString();
                            ArrayList arrayList3 = arrayList.isEmpty() ? null : arrayList;
                            if (i15 == 1) {
                                str = "L";
                            } else if (i15 == 2) {
                                str = "M";
                            } else if (i15 == 3) {
                                str = "Q";
                            } else {
                                if (i15 != 4) {
                                    throw null;
                                }
                                str = "H";
                            }
                            return new i(bArr2, sb2, arrayList3, str, i12, i11);
                        }
                        arrayList2 = arrayList;
                        i75 = i12;
                        i19 = i11;
                    } else {
                        arrayList = arrayList2;
                        if (gVar.d() < 16) {
                            throw V5.e.a();
                        }
                        i75 = gVar.f(8);
                        i19 = gVar.f(8);
                        i12 = i75;
                        i11 = i19;
                        if (enumC1170d == enumC1170d2) {
                        }
                    }
                }
                arrayList = arrayList2;
                i12 = i75;
                i11 = i19;
                if (enumC1170d == enumC1170d2) {
                }
            } catch (IllegalArgumentException unused2) {
                throw V5.e.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[Catch: b | e -> 0x0053, TryCatch #0 {b | e -> 0x0053, blocks: (B:10:0x0012, B:11:0x0023, B:13:0x002b, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:20:0x0042, B:25:0x0047), top: B:9:0x0012 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i r(Z5.b bVar, EnumMap enumMap) {
        V5.b bVar2;
        int i9;
        Z5.b bVar3;
        C0010c c0010c = new C0010c(bVar, 3);
        try {
            return q(c0010c, enumMap);
        } catch (V5.b e9) {
            bVar2 = e9;
            e = null;
            try {
                c0010c.p();
                c0010c.f820c = null;
                c0010c.f821d = null;
                c0010c.f818a = true;
                c0010c.o();
                c0010c.n();
                i9 = 0;
                while (true) {
                    bVar3 = (Z5.b) c0010c.f819b;
                    if (i9 < bVar3.f8177a) {
                        i q4 = q(c0010c, enumMap);
                        q4.f1559t = new C1171e();
                        return q4;
                    }
                    int i10 = i9 + 1;
                    for (int i11 = i10; i11 < bVar3.f8178b; i11++) {
                        if (bVar3.b(i9, i11) != bVar3.b(i11, i9)) {
                            bVar3.a(i11, i9);
                            bVar3.a(i9, i11);
                        }
                    }
                    i9 = i10;
                }
            } catch (V5.b | V5.e unused) {
                if (e != null) {
                    throw e;
                }
                throw bVar2;
            }
        } catch (V5.e e10) {
            e = e10;
            bVar2 = null;
            c0010c.p();
            c0010c.f820c = null;
            c0010c.f821d = null;
            c0010c.f818a = true;
            c0010c.o();
            c0010c.n();
            i9 = 0;
            while (true) {
                bVar3 = (Z5.b) c0010c.f819b;
                if (i9 < bVar3.f8177a) {
                }
                i9 = i10;
            }
        }
    }

    public C1211a s(float f9, int i9, int i10, float f10) {
        Z5.b bVar;
        C1211a b9;
        C1211a b10;
        int i11 = (int) (f10 * f9);
        int max = Math.max(0, i9 - i11);
        Z5.b bVar2 = (Z5.b) this.f8461b;
        int min = Math.min(bVar2.f8177a - 1, i9 + i11) - max;
        float f11 = 3.0f * f9;
        if (min < f11) {
            throw V5.i.f7080c;
        }
        int max2 = Math.max(0, i10 - i11);
        int min2 = Math.min(bVar2.f8178b - 1, i10 + i11) - max2;
        if (min2 < f11) {
            throw V5.i.f7080c;
        }
        r6.b bVar3 = new r6.b((Z5.b) this.f8461b, max, max2, min, min2, f9);
        int i12 = bVar3.f15740e;
        int i13 = bVar3.f15738c;
        int i14 = i12 + i13;
        int i15 = bVar3.f15741f;
        int i16 = (i15 / 2) + bVar3.f15739d;
        int[] iArr = new int[3];
        for (int i17 = 0; i17 < i15; i17++) {
            int i18 = ((i17 & 1) == 0 ? (i17 + 1) / 2 : -((i17 + 1) / 2)) + i16;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i19 = i13;
            while (true) {
                bVar = bVar3.f15736a;
                if (i19 >= i14 || bVar.b(i19, i18)) {
                    break;
                }
                i19++;
            }
            int i20 = 0;
            while (i19 < i14) {
                if (!bVar.b(i19, i18)) {
                    if (i20 == 1) {
                        i20++;
                    }
                    iArr[i20] = iArr[i20] + 1;
                } else if (i20 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i20 != 2) {
                    i20++;
                    iArr[i20] = iArr[i20] + 1;
                } else {
                    if (bVar3.a(iArr) && (b10 = bVar3.b(i18, i19, iArr)) != null) {
                        return b10;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i20 = 1;
                }
                i19++;
            }
            if (bVar3.a(iArr) && (b9 = bVar3.b(i18, i14, iArr)) != null) {
                return b9;
            }
        }
        ArrayList arrayList = bVar3.f15737b;
        if (arrayList.isEmpty()) {
            throw V5.i.f7080c;
        }
        return (C1211a) arrayList.get(0);
    }

    public AbstractC0495h0 t() {
        s sVar = (s) this.f8461b;
        sVar.getClass();
        V7.v vVar = U7.k.f6868a;
        Object obj = s.f6607e.get(sVar);
        if (obj == vVar) {
            obj = null;
        }
        return (AbstractC0495h0) obj;
    }

    public String u(String str, String str2) {
        C0364b c0364b = (C0364b) this.f8461b;
        Context context = c0364b.f8463b;
        if (str2 != null) {
            Locale a2 = C0364b.a(str2);
            Configuration configuration = new Configuration(c0364b.f8463b.getResources().getConfiguration());
            configuration.setLocale(a2);
            context = c0364b.f8463b.createConfigurationContext(configuration);
        }
        int identifier = context.getResources().getIdentifier(str, "string", c0364b.f8463b.getPackageName());
        if (identifier != 0) {
            return context.getResources().getString(identifier);
        }
        return null;
    }

    public void v(int i9, Y6.l lVar) {
        io.flutter.plugin.editing.i iVar = (io.flutter.plugin.editing.i) this.f8461b;
        iVar.d();
        iVar.f12753f = lVar;
        iVar.f12752e = new D0.j(2, i9, 6);
        iVar.f12755h.e(iVar);
        B b9 = lVar.f8086j;
        iVar.f12755h = new io.flutter.plugin.editing.f(b9 != null ? (Y6.n) b9.f3832d : null, iVar.f12748a);
        iVar.e(lVar);
        iVar.f12756i = true;
        if (iVar.f12752e.f1282b == 3) {
            iVar.f12761p = false;
        }
        iVar.m = null;
        iVar.f12755h.a(iVar);
    }

    public void w(double d4, double d7, double[] dArr) {
        io.flutter.plugin.editing.i iVar = (io.flutter.plugin.editing.i) this.f8461b;
        iVar.getClass();
        double[] dArr2 = new double[4];
        boolean z8 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d9 = dArr[12];
        double d10 = dArr[15];
        double d11 = d9 / d10;
        dArr2[1] = d11;
        dArr2[0] = d11;
        double d12 = dArr[13] / d10;
        dArr2[3] = d12;
        dArr2[2] = d12;
        I0.f fVar = new I0.f(5, dArr, dArr2, z8);
        fVar.a(d4, 0.0d);
        fVar.a(d4, d7);
        fVar.a(0.0d, d7);
        double d13 = iVar.f12748a.getContext().getResources().getDisplayMetrics().density;
        iVar.m = new Rect((int) (dArr2[0] * d13), (int) (dArr2[2] * d13), (int) Math.ceil(dArr2[1] * d13), (int) Math.ceil(dArr2[3] * d13));
    }

    public void x(Y6.n nVar) {
        Y6.n nVar2;
        int i9;
        int i10;
        io.flutter.plugin.editing.i iVar = (io.flutter.plugin.editing.i) this.f8461b;
        View view = iVar.f12748a;
        if (!iVar.f12756i && (nVar2 = iVar.f12760o) != null && (i9 = nVar2.f8094d) >= 0 && (i10 = nVar2.f8095e) > i9) {
            int i11 = i10 - i9;
            int i12 = nVar.f8095e;
            int i13 = nVar.f8094d;
            boolean z8 = true;
            if (i11 == i12 - i13) {
                int i14 = 0;
                while (true) {
                    if (i14 >= i11) {
                        z8 = false;
                        break;
                    } else if (nVar2.f8091a.charAt(i14 + i9) != nVar.f8091a.charAt(i14 + i13)) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            iVar.f12756i = z8;
        }
        iVar.f12760o = nVar;
        iVar.f12755h.f(nVar);
        if (iVar.f12756i) {
            iVar.f12749b.restartInput(view);
            iVar.f12756i = false;
        }
    }

    public float y(int i9, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        double sqrt;
        int i19;
        C0363a c0363a;
        int i20;
        int i21 = 1;
        boolean z8 = Math.abs(i12 - i10) > Math.abs(i11 - i9);
        if (z8) {
            i14 = i9;
            i13 = i10;
            i16 = i11;
            i15 = i12;
        } else {
            i13 = i9;
            i14 = i10;
            i15 = i11;
            i16 = i12;
        }
        int abs = Math.abs(i15 - i13);
        int abs2 = Math.abs(i16 - i14);
        int i22 = 2;
        int i23 = (-abs) / 2;
        int i24 = i13 < i15 ? 1 : -1;
        int i25 = i14 < i16 ? 1 : -1;
        int i26 = i15 + i24;
        int i27 = i13;
        int i28 = i14;
        int i29 = 0;
        while (true) {
            if (i27 == i26) {
                i17 = i13;
                i18 = i22;
                break;
            }
            int i30 = z8 ? i28 : i27;
            boolean z9 = z8;
            int i31 = z8 ? i27 : i28;
            i17 = i13;
            if (i29 == i21) {
                i19 = i21;
                i20 = i14;
                c0363a = this;
            } else {
                i19 = 0;
                c0363a = this;
                i20 = i14;
            }
            if (i19 == ((Z5.b) c0363a.f8461b).b(i30, i31)) {
                if (i29 == 2) {
                    int i32 = i27 - i17;
                    int i33 = i28 - i20;
                    sqrt = Math.sqrt((i33 * i33) + (i32 * i32));
                    break;
                }
                i29++;
            }
            i23 += abs2;
            if (i23 > 0) {
                if (i28 == i16) {
                    i18 = 2;
                    break;
                }
                i28 += i25;
                i23 -= abs;
            }
            i27 += i24;
            i13 = i17;
            i14 = i20;
            z8 = z9;
            i21 = 1;
            i22 = 2;
        }
        if (i29 != i18) {
            return Float.NaN;
        }
        int i34 = i26 - i17;
        sqrt = Math.sqrt((r8 * r8) + (i34 * i34));
        return (float) sqrt;
    }

    public float z(int i9, int i10, int i11, int i12) {
        float f9;
        float f10;
        float y8 = y(i9, i10, i11, i12);
        int i13 = i9 - (i11 - i9);
        Z5.b bVar = (Z5.b) this.f8461b;
        int i14 = 0;
        if (i13 < 0) {
            f9 = i9 / (i9 - i13);
            i13 = 0;
        } else {
            int i15 = bVar.f8177a;
            if (i13 >= i15) {
                float f11 = ((i15 - 1) - i9) / (i13 - i9);
                int i16 = i15 - 1;
                f9 = f11;
                i13 = i16;
            } else {
                f9 = 1.0f;
            }
        }
        float f12 = i10;
        int i17 = (int) (f12 - ((i12 - i10) * f9));
        if (i17 < 0) {
            f10 = f12 / (i10 - i17);
        } else {
            int i18 = bVar.f8178b;
            if (i17 >= i18) {
                f10 = ((i18 - 1) - i10) / (i17 - i10);
                i14 = i18 - 1;
            } else {
                i14 = i17;
                f10 = 1.0f;
            }
        }
        return (y(i9, i10, (int) (((i13 - i9) * f10) + i9), i14) + y8) - 1.0f;
    }

    @Override // p4.c
    public Object zza() {
        switch (this.f8460a) {
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return new C1033c(((u3.k) ((C0363a) this.f8461b).f8461b).f16552a);
            default:
                return ((u3.k) this.f8461b).f16552a;
        }
    }

    public /* synthetic */ C0363a(Object obj, int i9) {
        this.f8460a = i9;
        this.f8461b = obj;
    }

    public C0363a(int i9) {
        this.f8460a = i9;
        switch (i9) {
            case 22:
                this.f8461b = new Y6.f(C0446a.l, 6);
                break;
            case 29:
                this.f8461b = new p();
                break;
            default:
                this.f8461b = new s(C0497i0.f9639b);
                break;
        }
    }

    public C0363a(boolean z8) {
        this.f8460a = 8;
        this.f8461b = new AtomicBoolean(z8);
    }

    public C0363a(UUID uuid, int i9, byte[] bArr, UUID[] uuidArr) {
        this.f8460a = 27;
        this.f8461b = uuid;
    }
}
