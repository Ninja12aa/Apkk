package l0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.apache.tika.utils.StringUtils;

/* renamed from: l0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0954m {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f13919a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f13920b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f13921c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13922d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13923e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13924f;

    public C0954m(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        this.f13919a = container;
        this.f13920b = new ArrayList();
        this.f13921c = new ArrayList();
    }

    public static final C0954m i(ViewGroup container, C0930M fragmentManager) {
        kotlin.jvm.internal.k.f(container, "container");
        kotlin.jvm.internal.k.f(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.k.e(fragmentManager.H(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0954m) {
            return (C0954m) tag;
        }
        C0954m c0954m = new C0954m(container);
        container.setTag(R.id.special_effects_controller_view_tag, c0954m);
        return c0954m;
    }

    public static boolean j(ArrayList arrayList) {
        boolean z8;
        Iterator it = arrayList.iterator();
        loop0: while (true) {
            z8 = true;
            while (it.hasNext()) {
                a0 a0Var = (a0) it.next();
                if (!a0Var.f13881k.isEmpty()) {
                    ArrayList arrayList2 = a0Var.f13881k;
                    if (arrayList2 == null || !arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Z z9 = (Z) it2.next();
                            z9.getClass();
                            if (!(z9 instanceof C0950i)) {
                                break;
                            }
                        }
                    }
                }
                z8 = false;
            }
            break loop0;
        }
        if (z8) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                y7.m.M(arrayList3, ((a0) it3.next()).f13881k);
            }
            if (!arrayList3.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final void a(a0 operation) {
        kotlin.jvm.internal.k.f(operation, "operation");
        if (operation.f13879i) {
            h.e.a(operation.f13871a, operation.f13873c.V(), this.f13919a);
            operation.f13879i = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0203, code lost:
    
        if (((android.animation.AnimatorSet) r8.f9452c) != null) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0209, code lost:
    
        r8 = r9.f13873c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0211, code lost:
    
        if (r9.f13881k.isEmpty() != false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0233, code lost:
    
        if (r9.f13871a != 3) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0235, code lost:
    
        r9.f13879i = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0237, code lost:
    
        r9.f13880j.add(new l0.C0950i(r7));
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0217, code lost:
    
        if (l0.C0930M.J(2) == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0219, code lost:
    
        android.util.Log.v("FragmentManager", "Ignoring Animator set on " + r8 + " as this Fragment was involved in a Transition.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0205, code lost:
    
        r1.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0243, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x024b, code lost:
    
        if (r1.hasNext() == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x024d, code lost:
    
        r3 = (l0.C0948g) r1.next();
        r7 = (l0.a0) r3.f10757a;
        r8 = r7.f13873c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x025b, code lost:
    
        if (r5 != false) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0278, code lost:
    
        if (r6 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0295, code lost:
    
        r7.f13880j.add(new l0.C0947f(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x027e, code lost:
    
        if (l0.C0930M.J(2) == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0280, code lost:
    
        android.util.Log.v("FragmentManager", "Ignoring Animation set on " + r8 + " as Animations cannot run alongside Animators.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0261, code lost:
    
        if (l0.C0930M.J(2) == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0263, code lost:
    
        android.util.Log.v("FragmentManager", "Ignoring Animation set on " + r8 + " as Animations cannot run alongside Transitions.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02a0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        r6 = (l0.a0) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
    
        if (l0.C0930M.J(2) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
    
        android.util.Log.v("FragmentManager", "Executing operations from " + r5 + " to " + r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c7, code lost:
    
        r3 = new java.util.ArrayList();
        r7 = new java.util.ArrayList();
        r8 = ((l0.a0) y7.g.U(r18)).f13873c;
        r9 = r18.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e1, code lost:
    
        if (r9.hasNext() == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        r10 = ((l0.a0) r9.next()).f13873c.f13987X;
        r11 = r8.f13987X;
        r10.f13954b = r11.f13954b;
        r10.f13955c = r11.f13955c;
        r10.f13956d = r11.f13956d;
        r10.f13957e = r11.f13957e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0100, code lost:
    
        r8 = r18.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0104, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x010a, code lost:
    
        if (r8.hasNext() == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x010c, code lost:
    
        r9 = (l0.a0) r8.next();
        r3.add(new l0.C0948g(r9, r19));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x011c, code lost:
    
        if (r19 == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x011e, code lost:
    
        if (r9 != r5) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0120, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0125, code lost:
    
        r12 = new l0.C0953l(r9);
        r11 = r9.f13871a;
        r13 = r9.f13873c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x012c, code lost:
    
        if (r11 != 2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x012e, code lost:
    
        if (r19 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0130, code lost:
    
        r11 = r13.f13987X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0141, code lost:
    
        if (r9.f13871a != 2) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0143, code lost:
    
        if (r19 == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0145, code lost:
    
        r11 = r13.f13987X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0148, code lost:
    
        r11 = r13.f13987X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014a, code lost:
    
        if (r10 == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x014c, code lost:
    
        if (r19 == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014e, code lost:
    
        r10 = r13.f13987X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0154, code lost:
    
        r7.add(r12);
        r9.f13874d.add(new l0.RunnableC0945d(r17, r9, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0151, code lost:
    
        r13.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0133, code lost:
    
        r13.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0137, code lost:
    
        if (r19 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0139, code lost:
    
        r11 = r13.f13987X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013c, code lost:
    
        r13.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0122, code lost:
    
        if (r9 != r6) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0163, code lost:
    
        r1 = new java.util.ArrayList();
        r5 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0170, code lost:
    
        if (r5.hasNext() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0172, code lost:
    
        r6 = r5.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017d, code lost:
    
        if (((l0.C0953l) r6).d() != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017f, code lost:
    
        r1.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0183, code lost:
    
        r5 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0190, code lost:
    
        if (r1.hasNext() == false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0192, code lost:
    
        ((l0.C0953l) r1.next()).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x019c, code lost:
    
        r1 = r5.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a4, code lost:
    
        if (r1.hasNext() == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a6, code lost:
    
        ((l0.C0953l) r1.next()).getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01b0, code lost:
    
        r1 = new java.util.ArrayList();
        r5 = new java.util.ArrayList();
        r6 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c2, code lost:
    
        if (r6.hasNext() == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01c4, code lost:
    
        y7.m.M(r5, ((l0.a0) ((l0.C0948g) r6.next()).f10757a).f13881k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01d4, code lost:
    
        r5 = r5.isEmpty();
        r3 = r3.iterator();
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01e1, code lost:
    
        if (r3.hasNext() == false) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e3, code lost:
    
        r7 = (l0.C0948g) r3.next();
        r8 = r17.f13919a.getContext();
        r9 = (l0.a0) r7.f10757a;
        kotlin.jvm.internal.k.e(r8, "context");
        r8 = r7.l(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01fc, code lost:
    
        if (r8 != null) goto L161;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z8) {
        Object obj;
        Object obj2;
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Collecting Effects");
        }
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            a0 a0Var = (a0) obj2;
            View view = a0Var.f13873c.f13984U;
            kotlin.jvm.internal.k.e(view, "operation.fragment.mView");
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility != 0) {
                    if (visibility != 4 && visibility != 8) {
                        throw new IllegalArgumentException(h.e.i(visibility, "Unknown visibility "));
                    }
                } else if (a0Var.f13871a != 2) {
                    break;
                }
            }
        }
        a0 a0Var2 = (a0) obj2;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            a0 a0Var3 = (a0) previous;
            View view2 = a0Var3.f13873c.f13984U;
            kotlin.jvm.internal.k.e(view2, "operation.fragment.mView");
            if (view2.getAlpha() != 0.0f || view2.getVisibility() != 0) {
                int visibility2 = view2.getVisibility();
                if (visibility2 == 0) {
                    continue;
                } else if (visibility2 != 4 && visibility2 != 8) {
                    throw new IllegalArgumentException(h.e.i(visibility2, "Unknown visibility "));
                }
            }
            if (a0Var3.f13871a == 2) {
                obj = previous;
                break;
            }
        }
    }

    public final void c(ArrayList operations) {
        kotlin.jvm.internal.k.f(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            y7.m.M(arrayList, ((a0) it.next()).f13881k);
        }
        List c02 = y7.g.c0(y7.g.g0(arrayList));
        int size = c02.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((Z) c02.get(i9)).b(this.f13919a);
        }
        int size2 = operations.size();
        for (int i10 = 0; i10 < size2; i10++) {
            a((a0) operations.get(i10));
        }
        List c03 = y7.g.c0(operations);
        int size3 = c03.size();
        for (int i11 = 0; i11 < size3; i11++) {
            a0 a0Var = (a0) c03.get(i11);
            if (a0Var.f13881k.isEmpty()) {
                a0Var.b();
            }
        }
    }

    public final void d(int i9, int i10, C0937U c0937u) {
        synchronized (this.f13920b) {
            try {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
                kotlin.jvm.internal.k.e(abstractComponentCallbacksC0965x, "fragmentStateManager.fragment");
                a0 f9 = f(abstractComponentCallbacksC0965x);
                if (f9 == null) {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                    if (!abstractComponentCallbacksC0965x2.f14010z && !abstractComponentCallbacksC0965x2.f14009y) {
                        f9 = null;
                    }
                    f9 = g(abstractComponentCallbacksC0965x2);
                }
                if (f9 != null) {
                    f9.d(i9, i10);
                    return;
                }
                a0 a0Var = new a0(i9, i10, c0937u);
                this.f13920b.add(a0Var);
                a0Var.f13874d.add(new RunnableC0945d(this, a0Var, 1));
                a0Var.f13874d.add(new RunnableC0945d(this, a0Var, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        boolean z8;
        if (this.f13924f) {
            return;
        }
        if (!this.f13919a.isAttachedToWindow()) {
            h();
            this.f13923e = false;
            return;
        }
        synchronized (this.f13920b) {
            try {
                ArrayList e02 = y7.g.e0(this.f13921c);
                this.f13921c.clear();
                Iterator it = e02.iterator();
                while (true) {
                    z8 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    a0 a0Var = (a0) it.next();
                    if (this.f13920b.isEmpty() || !a0Var.f13873c.f14010z) {
                        z8 = false;
                    }
                    a0Var.f13877g = z8;
                }
                Iterator it2 = e02.iterator();
                while (it2.hasNext()) {
                    a0 a0Var2 = (a0) it2.next();
                    if (this.f13922d) {
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + a0Var2);
                        }
                        a0Var2.b();
                    } else {
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + a0Var2);
                        }
                        a0Var2.a(this.f13919a);
                    }
                    this.f13922d = false;
                    if (!a0Var2.f13876f) {
                        this.f13921c.add(a0Var2);
                    }
                }
                if (!this.f13920b.isEmpty()) {
                    l();
                    ArrayList e03 = y7.g.e0(this.f13920b);
                    if (e03.isEmpty()) {
                        return;
                    }
                    this.f13920b.clear();
                    this.f13921c.addAll(e03);
                    if (C0930M.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(e03, this.f13923e);
                    boolean j9 = j(e03);
                    Iterator it3 = e03.iterator();
                    boolean z9 = true;
                    while (it3.hasNext()) {
                        if (!((a0) it3.next()).f13873c.f14010z) {
                            z9 = false;
                        }
                    }
                    if (!z9 || j9) {
                        z8 = false;
                    }
                    this.f13922d = z8;
                    if (C0930M.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + j9 + " \ntransition = " + z9);
                    }
                    if (!z9) {
                        k(e03);
                        c(e03);
                    } else if (j9) {
                        k(e03);
                        int size = e03.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            a((a0) e03.get(i9));
                        }
                    }
                    this.f13923e = false;
                    if (C0930M.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final a0 f(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        Object obj;
        Iterator it = this.f13920b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            a0 a0Var = (a0) obj;
            if (kotlin.jvm.internal.k.a(a0Var.f13873c, abstractComponentCallbacksC0965x) && !a0Var.f13875e) {
                break;
            }
        }
        return (a0) obj;
    }

    public final a0 g(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        Object obj;
        Iterator it = this.f13921c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            a0 a0Var = (a0) obj;
            if (kotlin.jvm.internal.k.a(a0Var.f13873c, abstractComponentCallbacksC0965x) && !a0Var.f13875e) {
                break;
            }
        }
        return (a0) obj;
    }

    public final void h() {
        String str;
        String str2;
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f13919a.isAttachedToWindow();
        synchronized (this.f13920b) {
            try {
                l();
                k(this.f13920b);
                ArrayList e02 = y7.g.e0(this.f13921c);
                Iterator it = e02.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).f13877g = false;
                }
                Iterator it2 = e02.iterator();
                while (it2.hasNext()) {
                    a0 a0Var = (a0) it2.next();
                    if (C0930M.J(2)) {
                        if (isAttachedToWindow) {
                            str2 = StringUtils.EMPTY;
                        } else {
                            str2 = "Container " + this.f13919a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + a0Var);
                    }
                    a0Var.a(this.f13919a);
                }
                ArrayList e03 = y7.g.e0(this.f13920b);
                Iterator it3 = e03.iterator();
                while (it3.hasNext()) {
                    ((a0) it3.next()).f13877g = false;
                }
                Iterator it4 = e03.iterator();
                while (it4.hasNext()) {
                    a0 a0Var2 = (a0) it4.next();
                    if (C0930M.J(2)) {
                        if (isAttachedToWindow) {
                            str = StringUtils.EMPTY;
                        } else {
                            str = "Container " + this.f13919a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + a0Var2);
                    }
                    a0Var2.a(this.f13919a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            a0 a0Var = (a0) arrayList.get(i9);
            if (!a0Var.f13878h) {
                a0Var.f13878h = true;
                int i10 = a0Var.f13872b;
                C0937U c0937u = a0Var.l;
                if (i10 == 2) {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = c0937u.f13829c;
                    kotlin.jvm.internal.k.e(abstractComponentCallbacksC0965x, "fragmentStateManager.fragment");
                    View findFocus = abstractComponentCallbacksC0965x.f13984U.findFocus();
                    if (findFocus != null) {
                        abstractComponentCallbacksC0965x.n().f13963k = findFocus;
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + abstractComponentCallbacksC0965x);
                        }
                    }
                    View V4 = a0Var.f13873c.V();
                    if (V4.getParent() == null) {
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "Adding fragment " + abstractComponentCallbacksC0965x + " view " + V4 + " to container in onStart");
                        }
                        c0937u.b();
                        V4.setAlpha(0.0f);
                    }
                    if (V4.getAlpha() == 0.0f && V4.getVisibility() == 0) {
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "Making view " + V4 + " INVISIBLE in onStart");
                        }
                        V4.setVisibility(4);
                    }
                    C0963v c0963v = abstractComponentCallbacksC0965x.f13987X;
                    V4.setAlpha(c0963v == null ? 1.0f : c0963v.f13962j);
                    if (C0930M.J(2)) {
                        StringBuilder sb = new StringBuilder("Setting view alpha to ");
                        C0963v c0963v2 = abstractComponentCallbacksC0965x.f13987X;
                        sb.append(c0963v2 != null ? c0963v2.f13962j : 1.0f);
                        sb.append(" in onStart");
                        Log.v("FragmentManager", sb.toString());
                    }
                } else if (i10 == 3) {
                    AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x2 = c0937u.f13829c;
                    kotlin.jvm.internal.k.e(abstractComponentCallbacksC0965x2, "fragmentStateManager.fragment");
                    View V8 = abstractComponentCallbacksC0965x2.V();
                    if (C0930M.J(2)) {
                        Log.v("FragmentManager", "Clearing focus " + V8.findFocus() + " on view " + V8 + " for Fragment " + abstractComponentCallbacksC0965x2);
                    }
                    V8.clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            y7.m.M(arrayList2, ((a0) it.next()).f13881k);
        }
        List c02 = y7.g.c0(y7.g.g0(arrayList2));
        int size2 = c02.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Z z8 = (Z) c02.get(i11);
            z8.getClass();
            ViewGroup container = this.f13919a;
            kotlin.jvm.internal.k.f(container, "container");
            if (!z8.f13852a) {
                z8.d(container);
            }
            z8.f13852a = true;
        }
    }

    public final void l() {
        Iterator it = this.f13920b.iterator();
        while (it.hasNext()) {
            a0 a0Var = (a0) it.next();
            int i9 = 2;
            if (a0Var.f13872b == 2) {
                int visibility = a0Var.f13873c.V().getVisibility();
                if (visibility != 0) {
                    i9 = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException(h.e.i(visibility, "Unknown visibility "));
                        }
                        i9 = 3;
                    }
                }
                a0Var.d(i9, 1);
            }
        }
    }
}
