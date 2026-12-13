package D2;

import C0.B;
import S0.t0;
import U.D;
import U.L;
import Y4.C0327e;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import android.view.View;
import j.AbstractC0847a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.UUID;
import java.util.WeakHashMap;
import o4.C1035e;
import q.AbstractC1125m0;
import q.C1137t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1523r;
import y0.C1525t;
import z0.r;
import z0.s;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public int f1414a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1415b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1416c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1417d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1418e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1419f;

    public n(Long l, Long l8) {
        UUID randomUUID = UUID.randomUUID();
        kotlin.jvm.internal.k.e(randomUUID, "randomUUID()");
        this.f1415b = l;
        this.f1416c = l8;
        this.f1418e = randomUUID;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r8 < r0.f17969b) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(long j9, C1521p c1521p) {
        int i9 = this.f1414a;
        if (i9 != 0) {
            PriorityQueue priorityQueue = (PriorityQueue) this.f1418e;
            if (i9 != -1 && priorityQueue.size() >= this.f1414a) {
                r rVar = (r) priorityQueue.peek();
                String str = AbstractC1527v.f17731a;
            }
            ArrayDeque arrayDeque = (ArrayDeque) this.f1416c;
            C1521p c1521p2 = arrayDeque.isEmpty() ? new C1521p() : (C1521p) arrayDeque.pop();
            c1521p2.G(c1521p.a());
            System.arraycopy(c1521p.f17717a, c1521p.f17718b, c1521p2.f17717a, 0, c1521p2.a());
            r rVar2 = (r) this.f1419f;
            if (rVar2 != null && j9 == rVar2.f17969b) {
                rVar2.f17968a.add(c1521p2);
                return;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.f1417d;
            r rVar3 = arrayDeque2.isEmpty() ? new r() : (r) arrayDeque2.pop();
            rVar3.getClass();
            AbstractC1506a.c(j9 != -9223372036854775807L);
            ArrayList arrayList = rVar3.f17968a;
            AbstractC1506a.i(arrayList.isEmpty());
            rVar3.f17969b = j9;
            arrayList.add(c1521p2);
            priorityQueue.add(rVar3);
            this.f1419f = rVar3;
            int i10 = this.f1414a;
            if (i10 != -1) {
                c(i10);
                return;
            }
            return;
        }
        ((s) this.f1415b).f(j9, c1521p);
    }

    public void b() {
        View view = (View) this.f1415b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((C0327e) this.f1417d) != null) {
                if (((C0327e) this.f1419f) == null) {
                    this.f1419f = new C0327e();
                }
                C0327e c0327e = (C0327e) this.f1419f;
                c0327e.f7963c = null;
                c0327e.f7962b = false;
                c0327e.f7964d = null;
                c0327e.f7961a = false;
                WeakHashMap weakHashMap = L.f6624a;
                ColorStateList c3 = D.c(view);
                if (c3 != null) {
                    c0327e.f7962b = true;
                    c0327e.f7963c = c3;
                }
                PorterDuff.Mode d4 = D.d(view);
                if (d4 != null) {
                    c0327e.f7961a = true;
                    c0327e.f7964d = d4;
                }
                if (c0327e.f7962b || c0327e.f7961a) {
                    C1137t.e(background, c0327e, view.getDrawableState());
                    return;
                }
            }
            C0327e c0327e2 = (C0327e) this.f1418e;
            if (c0327e2 != null) {
                C1137t.e(background, c0327e2, view.getDrawableState());
                return;
            }
            C0327e c0327e3 = (C0327e) this.f1417d;
            if (c0327e3 != null) {
                C1137t.e(background, c0327e3, view.getDrawableState());
            }
        }
    }

    public void c(int i9) {
        ArrayList arrayList;
        while (true) {
            PriorityQueue priorityQueue = (PriorityQueue) this.f1418e;
            if (priorityQueue.size() <= i9) {
                return;
            }
            r rVar = (r) priorityQueue.poll();
            String str = AbstractC1527v.f17731a;
            int i10 = 0;
            while (true) {
                int size = rVar.f17968a.size();
                arrayList = rVar.f17968a;
                if (i10 >= size) {
                    break;
                }
                ((s) this.f1415b).f(rVar.f17969b, (C1521p) arrayList.get(i10));
                ((ArrayDeque) this.f1416c).push((C1521p) arrayList.get(i10));
                i10++;
            }
            arrayList.clear();
            r rVar2 = (r) this.f1419f;
            if (rVar2 != null && rVar2.f17969b == rVar.f17969b) {
                this.f1419f = null;
            }
            ((ArrayDeque) this.f1417d).push(rVar);
        }
    }

    public ColorStateList d() {
        C0327e c0327e = (C0327e) this.f1418e;
        if (c0327e != null) {
            return (ColorStateList) c0327e.f7963c;
        }
        return null;
    }

    public PorterDuff.Mode e() {
        C0327e c0327e = (C0327e) this.f1418e;
        if (c0327e != null) {
            return (PorterDuff.Mode) c0327e.f7964d;
        }
        return null;
    }

    public void f(AttributeSet attributeSet, int i9) {
        ColorStateList f9;
        View view = (View) this.f1415b;
        Context context = view.getContext();
        int[] iArr = AbstractC0847a.f13299z;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, i9);
        TypedArray typedArray = (TypedArray) z8.f14638b;
        View view2 = (View) this.f1415b;
        L.l(view2, view2.getContext(), iArr, attributeSet, (TypedArray) z8.f14638b, i9);
        try {
            if (typedArray.hasValue(0)) {
                this.f1414a = typedArray.getResourceId(0, -1);
                C1137t c1137t = (C1137t) this.f1416c;
                Context context2 = view.getContext();
                int i10 = this.f1414a;
                synchronized (c1137t) {
                    f9 = c1137t.f15377a.f(context2, i10);
                }
                if (f9 != null) {
                    j(f9);
                }
            }
            if (typedArray.hasValue(1)) {
                D.i(view, z8.t(1));
            }
            if (typedArray.hasValue(2)) {
                D.j(view, AbstractC1125m0.c(typedArray.getInt(2, -1), null));
            }
            z8.A();
        } catch (Throwable th) {
            z8.A();
            throw th;
        }
    }

    public void g() {
        this.f1414a = -1;
        j(null);
        b();
    }

    public void h(int i9) {
        ColorStateList colorStateList;
        this.f1414a = i9;
        C1137t c1137t = (C1137t) this.f1416c;
        if (c1137t != null) {
            Context context = ((View) this.f1415b).getContext();
            synchronized (c1137t) {
                colorStateList = c1137t.f15377a.f(context, i9);
            }
        } else {
            colorStateList = null;
        }
        j(colorStateList);
        b();
    }

    public void i(Runnable runnable) {
        C1525t c1525t = (C1525t) this.f1415b;
        if (c1525t.f17726a.getLooper().getThread().isAlive()) {
            c1525t.c(runnable);
        }
    }

    public void j(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C0327e) this.f1417d) == null) {
                this.f1417d = new C0327e();
            }
            C0327e c0327e = (C0327e) this.f1417d;
            c0327e.f7963c = colorStateList;
            c0327e.f7962b = true;
        } else {
            this.f1417d = null;
        }
        b();
    }

    public void k(int i9) {
        AbstractC1506a.i(i9 >= 0);
        this.f1414a = i9;
        c(i9);
    }

    public void l(ColorStateList colorStateList) {
        if (((C0327e) this.f1418e) == null) {
            this.f1418e = new C0327e();
        }
        C0327e c0327e = (C0327e) this.f1418e;
        c0327e.f7963c = colorStateList;
        c0327e.f7962b = true;
        b();
    }

    public void m(PorterDuff.Mode mode) {
        if (((C0327e) this.f1418e) == null) {
            this.f1418e = new C0327e();
        }
        C0327e c0327e = (C0327e) this.f1418e;
        c0327e.f7964d = mode;
        c0327e.f7961a = true;
        b();
    }

    public void n(Object obj) {
        Object obj2 = this.f1418e;
        this.f1418e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        C0.D d4 = (C0.D) this.f1417d;
        d4.getClass();
        ((Integer) obj2).getClass();
        Integer num = (Integer) obj;
        int intValue = num.intValue();
        C0.L l = d4.f624a;
        l.Y();
        l.K(num, 1, 10);
        l.K(num, 2, 10);
        l.m.e(21, new B(intValue, 1));
    }

    public void o() {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(q2.s.a()).edit();
        Long l = (Long) this.f1415b;
        edit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l != null ? l.longValue() : 0L);
        Long l8 = (Long) this.f1416c;
        edit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l8 != null ? l8.longValue() : 0L);
        edit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f1414a);
        edit.putString("com.facebook.appevents.SessionInfo.sessionId", ((UUID) this.f1418e).toString());
        edit.apply();
        p pVar = (p) this.f1419f;
        if (pVar == null || pVar == null) {
            return;
        }
        SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(q2.s.a()).edit();
        edit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", (String) pVar.f1425c);
        edit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", pVar.f1424b);
        edit2.apply();
    }

    public n(View view) {
        this.f1414a = -1;
        this.f1415b = view;
        this.f1416c = C1137t.a();
    }

    public n(s sVar) {
        this.f1415b = sVar;
        this.f1416c = new ArrayDeque();
        this.f1417d = new ArrayDeque();
        this.f1418e = new PriorityQueue();
        this.f1414a = -1;
    }

    public n(Object obj, Looper looper, Looper looper2, C1523r c1523r, C0.D d4) {
        this.f1415b = c1523r.a(looper, null);
        this.f1416c = c1523r.a(looper2, null);
        this.f1418e = obj;
        this.f1419f = obj;
        this.f1417d = d4;
    }

    public n(int[] iArr, t0[] t0VarArr, int[] iArr2, int[][][] iArr3, t0 t0Var) {
        this.f1415b = iArr;
        this.f1416c = t0VarArr;
        this.f1418e = iArr3;
        this.f1417d = iArr2;
        this.f1419f = t0Var;
        this.f1414a = iArr.length;
    }
}
