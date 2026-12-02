package B0;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.github.dart_lang.jni.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import t5.AbstractC1729h;
import t5.AbstractC1735n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0052o {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f604a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f605b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f606c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f607d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f608e;

    public C0052o(ViewGroup viewGroup) {
        G5.i.f("container", viewGroup);
        this.f604a = viewGroup;
        this.f605b = new ArrayList();
        this.f606c = new ArrayList();
    }

    public static final C0052o i(ViewGroup viewGroup, Y y2) {
        G5.i.f("container", viewGroup);
        G5.i.f("fragmentManager", y2);
        G5.i.e("fragmentManager.specialEffectsControllerFactory", y2.I());
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0052o) {
            return (C0052o) tag;
        }
        C0052o c0052o = new C0052o(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, c0052o);
        return c0052o;
    }

    public final void a(k0 k0Var) {
        G5.i.f("operation", k0Var);
        if (k0Var.f598i) {
            k0Var.f590a.a(k0Var.f592c.O(), this.f604a);
            k0Var.f598i = false;
        }
    }

    public final void b(ArrayList arrayList, boolean z3) {
        Object obj;
        Object obj2;
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                obj2 = it.next();
                k0 k0Var = (k0) obj2;
                m0 m0Var = o0.Companion;
                View view = k0Var.f592c.f392z0;
                G5.i.e("operation.fragment.mView", view);
                m0Var.getClass();
                o0 a6 = m0.a(view);
                o0 o0Var = o0.VISIBLE;
                if (a6 == o0Var && k0Var.f590a != o0Var) {
                    break;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        k0 k0Var2 = (k0) obj2;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            k0 k0Var3 = (k0) previous;
            m0 m0Var2 = o0.Companion;
            View view2 = k0Var3.f592c.f392z0;
            G5.i.e("operation.fragment.mView", view2);
            m0Var2.getClass();
            o0 a7 = m0.a(view2);
            o0 o0Var2 = o0.VISIBLE;
            if (a7 != o0Var2 && k0Var3.f590a == o0Var2) {
                obj = previous;
                break;
            }
        }
        k0 k0Var4 = (k0) obj;
        if (Y.K(2)) {
            Log.v("FragmentManager", "Executing operations from " + k0Var2 + " to " + k0Var4);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        C c6 = ((k0) AbstractC1729h.r(arrayList)).f592c;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C0062z c0062z = ((k0) it2.next()).f592c.f350C0;
            C0062z c0062z2 = c6.f350C0;
            c0062z.f639b = c0062z2.f639b;
            c0062z.f640c = c0062z2.f640c;
            c0062z.f641d = c0062z2.f641d;
            c0062z.f642e = c0062z2.f642e;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            boolean z4 = false;
            if (!it3.hasNext()) {
                break;
            }
            k0 k0Var5 = (k0) it3.next();
            arrayList2.add(new C0045h(k0Var5, z3));
            if (!z3 ? k0Var5 == k0Var4 : k0Var5 == k0Var2) {
                z4 = true;
            }
            C c7 = k0Var5.f592c;
            AbstractC0050m abstractC0050m = new AbstractC0050m(k0Var5);
            o0 o0Var3 = k0Var5.f590a;
            o0 o0Var4 = o0.VISIBLE;
            if (o0Var3 == o0Var4) {
                if (z3) {
                    C0062z c0062z3 = c7.f350C0;
                } else {
                    c7.getClass();
                }
            } else if (z3) {
                C0062z c0062z4 = c7.f350C0;
            } else {
                c7.getClass();
            }
            if (k0Var5.f590a == o0Var4) {
                if (z3) {
                    C0062z c0062z5 = c7.f350C0;
                } else {
                    C0062z c0062z6 = c7.f350C0;
                }
            }
            if (z4) {
                if (z3) {
                    C0062z c0062z7 = c7.f350C0;
                } else {
                    c7.getClass();
                }
            }
            arrayList3.add(abstractC0050m);
            k0Var5.f593d.add(new RunnableC0041d(this, k0Var5, 0));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            if (!((C0051n) next).j()) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = arrayList4.iterator();
        while (it5.hasNext()) {
            ((C0051n) it5.next()).getClass();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((C0051n) it6.next()).getClass();
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        Iterator it7 = arrayList2.iterator();
        while (it7.hasNext()) {
            AbstractC1735n.h(((k0) ((C0045h) it7.next()).f602a).f599k, arrayList7);
        }
        boolean isEmpty = arrayList7.isEmpty();
        Iterator it8 = arrayList2.iterator();
        boolean z6 = false;
        while (it8.hasNext()) {
            C0045h c0045h = (C0045h) it8.next();
            Context context = this.f604a.getContext();
            k0 k0Var6 = (k0) c0045h.f602a;
            G5.i.e("context", context);
            io.sentry.internal.debugmeta.b o6 = c0045h.o(context);
            if (o6 != null) {
                if (((AnimatorSet) o6.f9934M) == null) {
                    arrayList6.add(c0045h);
                } else {
                    C c8 = k0Var6.f592c;
                    if (!k0Var6.f599k.isEmpty()) {
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "Ignoring Animator set on " + c8 + " as this Fragment was involved in a Transition.");
                        }
                    } else {
                        if (k0Var6.f590a == o0.GONE) {
                            k0Var6.f598i = false;
                        }
                        k0Var6.j.add(new C0047j(c0045h));
                        z6 = true;
                    }
                }
            }
        }
        Iterator it9 = arrayList6.iterator();
        while (it9.hasNext()) {
            C0045h c0045h2 = (C0045h) it9.next();
            k0 k0Var7 = (k0) c0045h2.f602a;
            C c9 = k0Var7.f592c;
            if (!isEmpty) {
                if (Y.K(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + c9 + " as Animations cannot run alongside Transitions.");
                }
            } else if (z6) {
                if (Y.K(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + c9 + " as Animations cannot run alongside Animators.");
                }
            } else {
                k0Var7.j.add(new C0044g(c0045h2));
            }
        }
    }

    public final void c(List list) {
        G5.i.f("operations", list);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1735n.h(((k0) it.next()).f599k, arrayList);
        }
        List x6 = AbstractC1729h.x(AbstractC1729h.A(arrayList));
        int size = x6.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((j0) x6.get(i6)).b(this.f604a);
        }
        int size2 = list.size();
        for (int i7 = 0; i7 < size2; i7++) {
            a((k0) list.get(i7));
        }
        List x7 = AbstractC1729h.x(list);
        int size3 = x7.size();
        for (int i8 = 0; i8 < size3; i8++) {
            k0 k0Var = (k0) x7.get(i8);
            if (k0Var.f599k.isEmpty()) {
                k0Var.b();
            }
        }
    }

    public final void d(o0 o0Var, l0 l0Var, f0 f0Var) {
        synchronized (this.f605b) {
            try {
                C c6 = f0Var.f557c;
                G5.i.e("fragmentStateManager.fragment", c6);
                k0 f2 = f(c6);
                if (f2 == null) {
                    C c7 = f0Var.f557c;
                    if (c7.f374f0) {
                        f2 = g(c7);
                    } else {
                        f2 = null;
                    }
                }
                if (f2 != null) {
                    f2.d(o0Var, l0Var);
                    return;
                }
                k0 k0Var = new k0(o0Var, l0Var, f0Var);
                this.f605b.add(k0Var);
                k0Var.f593d.add(new RunnableC0041d(this, k0Var, 1));
                k0Var.f593d.add(new RunnableC0041d(this, k0Var, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0199 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x0017, B:14:0x0020, B:15:0x002f, B:17:0x0035, B:19:0x0041, B:20:0x0060, B:23:0x0072, B:26:0x0076, B:30:0x006f, B:34:0x007c, B:35:0x008b, B:37:0x0092, B:39:0x009e, B:40:0x00b4, B:43:0x00cb, B:46:0x00cf, B:51:0x00c6, B:52:0x00c8, B:54:0x00d5, B:58:0x00e6, B:60:0x00f6, B:61:0x00fd, B:62:0x0108, B:64:0x010e, B:66:0x011c, B:68:0x0120, B:72:0x0142, B:78:0x0127, B:79:0x012b, B:81:0x0131, B:90:0x014d, B:91:0x0156, B:93:0x015c, B:95:0x0168, B:99:0x0172, B:100:0x0191, B:102:0x0199, B:104:0x017b, B:106:0x0185), top: B:11:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0172 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x0017, B:14:0x0020, B:15:0x002f, B:17:0x0035, B:19:0x0041, B:20:0x0060, B:23:0x0072, B:26:0x0076, B:30:0x006f, B:34:0x007c, B:35:0x008b, B:37:0x0092, B:39:0x009e, B:40:0x00b4, B:43:0x00cb, B:46:0x00cf, B:51:0x00c6, B:52:0x00c8, B:54:0x00d5, B:58:0x00e6, B:60:0x00f6, B:61:0x00fd, B:62:0x0108, B:64:0x010e, B:66:0x011c, B:68:0x0120, B:72:0x0142, B:78:0x0127, B:79:0x012b, B:81:0x0131, B:90:0x014d, B:91:0x0156, B:93:0x015c, B:95:0x0168, B:99:0x0172, B:100:0x0191, B:102:0x0199, B:104:0x017b, B:106:0x0185), top: B:11:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        boolean z3;
        boolean z4;
        if (this.f608e) {
            return;
        }
        if (!this.f604a.isAttachedToWindow()) {
            h();
            this.f607d = false;
            return;
        }
        synchronized (this.f605b) {
            try {
                if (this.f605b.isEmpty()) {
                    ArrayList y2 = AbstractC1729h.y(this.f606c);
                    this.f606c.clear();
                    Iterator it = y2.iterator();
                    while (it.hasNext()) {
                        k0 k0Var = (k0) it.next();
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + k0Var + " with no incoming pendingOperations");
                        }
                        ViewGroup viewGroup = this.f604a;
                        k0Var.getClass();
                        G5.i.f("container", viewGroup);
                        if (!k0Var.f594e) {
                            k0Var.a(viewGroup);
                        }
                        if (!k0Var.f595f) {
                            this.f606c.add(k0Var);
                        }
                    }
                } else {
                    ArrayList y6 = AbstractC1729h.y(this.f606c);
                    this.f606c.clear();
                    Iterator it2 = y6.iterator();
                    while (true) {
                        z3 = true;
                        if (!it2.hasNext()) {
                            break;
                        }
                        k0 k0Var2 = (k0) it2.next();
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + k0Var2);
                        }
                        ViewGroup viewGroup2 = this.f604a;
                        boolean z6 = k0Var2.f592c.f374f0;
                        G5.i.f("container", viewGroup2);
                        if (!k0Var2.f594e) {
                            if (z6) {
                                k0Var2.f596g = true;
                            }
                            k0Var2.a(viewGroup2);
                        }
                        if (!k0Var2.f595f) {
                            this.f606c.add(k0Var2);
                        }
                    }
                    k();
                    ArrayList y7 = AbstractC1729h.y(this.f605b);
                    if (y7.isEmpty()) {
                        return;
                    }
                    this.f605b.clear();
                    this.f606c.addAll(y7);
                    if (Y.K(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    b(y7, this.f607d);
                    Iterator it3 = y7.iterator();
                    boolean z7 = true;
                    boolean z8 = true;
                    while (it3.hasNext()) {
                        k0 k0Var3 = (k0) it3.next();
                        if (!k0Var3.f599k.isEmpty()) {
                            ArrayList arrayList = k0Var3.f599k;
                            if (arrayList == null || !arrayList.isEmpty()) {
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    j0 j0Var = (j0) it4.next();
                                    j0Var.getClass();
                                    if (!(j0Var instanceof C0047j)) {
                                    }
                                }
                            }
                            z4 = true;
                            if (k0Var3.f592c.f374f0) {
                                z7 = false;
                            }
                            z8 = z4;
                        }
                        z4 = false;
                        if (k0Var3.f592c.f374f0) {
                        }
                        z8 = z4;
                    }
                    if (z8) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it5 = y7.iterator();
                        while (it5.hasNext()) {
                            AbstractC1735n.h(((k0) it5.next()).f599k, arrayList2);
                        }
                        if (!arrayList2.isEmpty()) {
                            if (z7) {
                                j(y7);
                                c(y7);
                            } else if (z3) {
                                j(y7);
                                int size = y7.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    a((k0) y7.get(i6));
                                }
                            }
                            this.f607d = false;
                            if (Y.K(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                            }
                        }
                    }
                    z3 = false;
                    if (z7) {
                    }
                    this.f607d = false;
                    if (Y.K(2)) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final k0 f(C c6) {
        Object obj;
        Iterator it = this.f605b.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                k0 k0Var = (k0) obj;
                if (G5.i.a(k0Var.f592c, c6) && !k0Var.f594e) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (k0) obj;
    }

    public final k0 g(C c6) {
        Object obj;
        Iterator it = this.f606c.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                k0 k0Var = (k0) obj;
                if (G5.i.a(k0Var.f592c, c6) && !k0Var.f594e) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (k0) obj;
    }

    public final void h() {
        String str;
        String str2;
        if (Y.K(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f604a.isAttachedToWindow();
        synchronized (this.f605b) {
            try {
                k();
                j(this.f605b);
                Iterator it = AbstractC1729h.y(this.f606c).iterator();
                while (it.hasNext()) {
                    k0 k0Var = (k0) it.next();
                    if (Y.K(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f604a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + k0Var);
                    }
                    k0Var.a(this.f604a);
                }
                Iterator it2 = AbstractC1729h.y(this.f605b).iterator();
                while (it2.hasNext()) {
                    k0 k0Var2 = (k0) it2.next();
                    if (Y.K(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.f604a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + k0Var2);
                    }
                    k0Var2.a(this.f604a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(List list) {
        float f2;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            k0 k0Var = (k0) list.get(i6);
            f0 f0Var = k0Var.f600l;
            if (!k0Var.f597h) {
                k0Var.f597h = true;
                l0 l0Var = k0Var.f591b;
                if (l0Var == l0.ADDING) {
                    C c6 = f0Var.f557c;
                    G5.i.e("fragmentStateManager.fragment", c6);
                    View findFocus = c6.f392z0.findFocus();
                    if (findFocus != null) {
                        c6.k().f647k = findFocus;
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + c6);
                        }
                    }
                    View O6 = k0Var.f592c.O();
                    if (O6.getParent() == null) {
                        f0Var.b();
                        O6.setAlpha(0.0f);
                    }
                    if (O6.getAlpha() == 0.0f && O6.getVisibility() == 0) {
                        O6.setVisibility(4);
                    }
                    C0062z c0062z = c6.f350C0;
                    if (c0062z == null) {
                        f2 = 1.0f;
                    } else {
                        f2 = c0062z.j;
                    }
                    O6.setAlpha(f2);
                } else if (l0Var == l0.REMOVING) {
                    C c7 = f0Var.f557c;
                    G5.i.e("fragmentStateManager.fragment", c7);
                    View O7 = c7.O();
                    if (Y.K(2)) {
                        Log.v("FragmentManager", "Clearing focus " + O7.findFocus() + " on view " + O7 + " for Fragment " + c7);
                    }
                    O7.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC1735n.h(((k0) it.next()).f599k, arrayList);
        }
        List x6 = AbstractC1729h.x(AbstractC1729h.A(arrayList));
        int size2 = x6.size();
        for (int i7 = 0; i7 < size2; i7++) {
            j0 j0Var = (j0) x6.get(i7);
            j0Var.getClass();
            ViewGroup viewGroup = this.f604a;
            G5.i.f("container", viewGroup);
            if (!j0Var.f587a) {
                j0Var.d(viewGroup);
            }
            j0Var.f587a = true;
        }
    }

    public final void k() {
        Iterator it = this.f605b.iterator();
        while (it.hasNext()) {
            k0 k0Var = (k0) it.next();
            if (k0Var.f591b == l0.ADDING) {
                View O6 = k0Var.f592c.O();
                m0 m0Var = o0.Companion;
                int visibility = O6.getVisibility();
                m0Var.getClass();
                k0Var.d(m0.b(visibility), l0.NONE);
            }
        }
    }
}
