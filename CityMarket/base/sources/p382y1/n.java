package p382y1;

import B.l;
import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.NonNull;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.WeakHashMap;
import p080f0.e;
import p080f0.f;
import p302t0.j;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class n implements Cloneable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int[] f37734u = {2, 1, 3, 4};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f37735v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadLocal<p080f0.a<Animator, b>> f37736w = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f37738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f37739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TimeInterpolator f37740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<Integer> f37741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<View> f37742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f37743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v f37744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f37745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f37746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<u> f37747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<u> f37748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<Animator> f37749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f37750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f37751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f37752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<d> f37753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<Animator> f37754r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f37755s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public a f37756t;

    /* JADX INFO: compiled from: Transition.java */
    public class a extends j {
        public final Path a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f37757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final u f37759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final I f37760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final n f37761e;

        public b(View view, String str, n nVar, I i10, u uVar) {
            this.f37757a = view;
            this.f37758b = str;
            this.f37759c = uVar;
            this.f37760d = i10;
            this.f37761e = nVar;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static abstract class c {
    }

    /* JADX INFO: compiled from: Transition.java */
    public interface d {
        void a();

        void b();

        void c(@NonNull n nVar);

        void d();

        void e(@NonNull n nVar);
    }

    public n() {
        this.f37737a = getClass().getName();
        this.f37738b = -1L;
        this.f37739c = -1L;
        this.f37740d = null;
        this.f37741e = new ArrayList<>();
        this.f37742f = new ArrayList<>();
        this.f37743g = new v();
        this.f37744h = new v();
        this.f37745i = null;
        this.f37746j = f37734u;
        this.f37749m = new ArrayList<>();
        this.f37750n = 0;
        this.f37751o = false;
        this.f37752p = false;
        this.f37753q = null;
        this.f37754r = new ArrayList<>();
        this.f37756t = f37735v;
    }

    @SuppressLint({"RestrictedApi"})
    public n(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        this.f37737a = getClass().getName();
        this.f37738b = -1L;
        this.f37739c = -1L;
        this.f37740d = null;
        this.f37741e = new ArrayList<>();
        this.f37742f = new ArrayList<>();
        this.f37743g = new v();
        this.f37744h = new v();
        this.f37745i = null;
        int[] iArr = f37734u;
        this.f37746j = iArr;
        this.f37749m = new ArrayList<>();
        this.f37750n = 0;
        this.f37751o = false;
        this.f37752p = false;
        this.f37753q = null;
        this.f37754r = new ArrayList<>();
        this.f37756t = f37735v;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f37729a);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jC = j.c(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jC >= 0) {
            A(jC);
        }
        long j10 = j.e(xmlResourceParser, "startDelay") ? typedArrayObtainStyledAttributes.getInt(2, -1) : -1;
        if (j10 > 0) {
            F(j10);
        }
        int resourceId = !j.e(xmlResourceParser, "interpolator") ? 0 : typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId > 0) {
            C(AnimationUtils.loadInterpolator(context, resourceId));
        }
        String string = !j.e(xmlResourceParser, "matchOrder") ? null : typedArrayObtainStyledAttributes.getString(3);
        if (string != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
            int[] iArr2 = new int[stringTokenizer.countTokens()];
            int i10 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String strTrim = stringTokenizer.nextToken().trim();
                if ("id".equalsIgnoreCase(strTrim)) {
                    iArr2[i10] = 3;
                } else if ("instance".equalsIgnoreCase(strTrim)) {
                    iArr2[i10] = 1;
                } else if (Constants.NAME.equalsIgnoreCase(strTrim)) {
                    iArr2[i10] = 2;
                } else if ("itemId".equalsIgnoreCase(strTrim)) {
                    iArr2[i10] = 4;
                } else {
                    if (!strTrim.isEmpty()) {
                        throw new InflateException(android.support.v4.media.session.c.k("Unknown match type in matchOrder: '", strTrim, "'"));
                    }
                    int[] iArr3 = new int[iArr2.length - 1];
                    System.arraycopy(iArr2, 0, iArr3, 0, i10);
                    i10--;
                    iArr2 = iArr3;
                }
                i10++;
            }
            if (iArr2.length == 0) {
                this.f37746j = iArr;
            } else {
                for (int i11 = 0; i11 < iArr2.length; i11++) {
                    int i12 = iArr2[i11];
                    if (i12 < 1 || i12 > 4) {
                        throw new IllegalArgumentException("matches contains invalid value");
                    }
                    for (int i13 = 0; i13 < i11; i13++) {
                        if (iArr2[i13] == i12) {
                            throw new IllegalArgumentException("matches contains a duplicate value");
                        }
                    }
                }
                this.f37746j = (int[]) iArr2.clone();
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void d(v vVar, View view, u uVar) {
        vVar.f37785a.put(view, uVar);
        int id2 = view.getId();
        if (id2 >= 0) {
            SparseArray<View> sparseArray = vVar.f37786b;
            if (sparseArray.indexOfKey(id2) >= 0) {
                sparseArray.put(id2, null);
            } else {
                sparseArray.put(id2, view);
            }
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        String strK = L.d.k(view);
        if (strK != null) {
            p080f0.a<String, View> aVar = vVar.f37788d;
            if (aVar.containsKey(strK)) {
                aVar.put(strK, null);
            } else {
                aVar.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                e<View> eVar = vVar.f37787c;
                if (eVar.f27201a) {
                    int i10 = eVar.f27204d;
                    long[] jArr = eVar.f27202b;
                    Object[] objArr = eVar.f27203c;
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        Object obj = objArr[i12];
                        if (obj != f.f27205a) {
                            if (i12 != i11) {
                                jArr[i11] = jArr[i12];
                                objArr[i11] = obj;
                                objArr[i12] = null;
                            }
                            i11++;
                        }
                    }
                    eVar.f27201a = false;
                    eVar.f27204d = i11;
                }
                if (p095g0.a.b(eVar.f27202b, eVar.f27204d, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    eVar.f(itemIdAtPosition, view);
                    return;
                }
                View viewC = eVar.c(itemIdAtPosition);
                if (viewC != null) {
                    viewC.setHasTransientState(false);
                    eVar.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public static p080f0.a<Animator, b> q() {
        ThreadLocal<p080f0.a<Animator, b>> threadLocal = f37736w;
        p080f0.a<Animator, b> aVar = threadLocal.get();
        if (aVar != null) {
            return aVar;
        }
        p080f0.a<Animator, b> aVar2 = new p080f0.a<>();
        threadLocal.set(aVar2);
        return aVar2;
    }

    @NonNull
    public void A(long j10) {
        this.f37739c = j10;
    }

    public void B(c cVar) {
        this.f37755s = cVar;
    }

    @NonNull
    public void C(TimeInterpolator timeInterpolator) {
        this.f37740d = timeInterpolator;
    }

    public void D(a aVar) {
        if (aVar == null) {
            this.f37756t = f37735v;
        } else {
            this.f37756t = aVar;
        }
    }

    public void E() {
    }

    @NonNull
    public void F(long j10) {
        this.f37738b = j10;
    }

    public final void G() {
        if (this.f37750n == 0) {
            ArrayList<d> arrayList = this.f37753q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f37753q.clone();
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((d) arrayList2.get(i10)).e(this);
                }
            }
            this.f37752p = false;
        }
        this.f37750n++;
    }

    public String H(String str) {
        StringBuilder sbN = android.support.v4.media.session.c.n(str);
        sbN.append(getClass().getSimpleName());
        sbN.append("@");
        sbN.append(Integer.toHexString(hashCode()));
        sbN.append(": ");
        String string = sbN.toString();
        if (this.f37739c != -1) {
            string = android.support.v4.media.session.c.l(l.l(string, "dur("), this.f37739c, ") ");
        }
        if (this.f37738b != -1) {
            string = android.support.v4.media.session.c.l(l.l(string, "dly("), this.f37738b, ") ");
        }
        if (this.f37740d != null) {
            StringBuilder sbL = l.l(string, "interp(");
            sbL.append(this.f37740d);
            sbL.append(") ");
            string = sbL.toString();
        }
        ArrayList<Integer> arrayList = this.f37741e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f37742f;
        if (size <= 0 && arrayList2.size() <= 0) {
            return string;
        }
        String strL = androidx.camera.camera2.pipe.internal.j.l(string, "tgts(");
        if (arrayList.size() > 0) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (i10 > 0) {
                    strL = androidx.camera.camera2.pipe.internal.j.l(strL, ", ");
                }
                StringBuilder sbN2 = android.support.v4.media.session.c.n(strL);
                sbN2.append(arrayList.get(i10));
                strL = sbN2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                if (i11 > 0) {
                    strL = androidx.camera.camera2.pipe.internal.j.l(strL, ", ");
                }
                StringBuilder sbN3 = android.support.v4.media.session.c.n(strL);
                sbN3.append(arrayList2.get(i11));
                strL = sbN3.toString();
            }
        }
        return androidx.camera.camera2.pipe.internal.j.l(strL, ")");
    }

    @NonNull
    public void a(@NonNull d dVar) {
        if (this.f37753q == null) {
            this.f37753q = new ArrayList<>();
        }
        this.f37753q.add(dVar);
    }

    @NonNull
    public void c(@NonNull View view) {
        this.f37742f.add(view);
    }

    public void cancel() {
        ArrayList<Animator> arrayList = this.f37749m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).cancel();
        }
        ArrayList<d> arrayList2 = this.f37753q;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        ArrayList arrayList3 = (ArrayList) this.f37753q.clone();
        int size2 = arrayList3.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((d) arrayList3.get(i10)).b();
        }
    }

    public abstract void f(@NonNull u uVar);

    public final void g(View view, boolean z10) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            u uVar = new u(view);
            if (z10) {
                i(uVar);
            } else {
                f(uVar);
            }
            uVar.f37784c.add(this);
            h(uVar);
            if (z10) {
                d(this.f37743g, view, uVar);
            } else {
                d(this.f37744h, view, uVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                g(viewGroup.getChildAt(i10), z10);
            }
        }
    }

    public void h(u uVar) {
    }

    public abstract void i(@NonNull u uVar);

    public final void j(ViewGroup viewGroup, boolean z10) {
        k(z10);
        ArrayList<Integer> arrayList = this.f37741e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f37742f;
        if (size <= 0 && arrayList2.size() <= 0) {
            g(viewGroup, z10);
            return;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i10).intValue());
            if (viewFindViewById != null) {
                u uVar = new u(viewFindViewById);
                if (z10) {
                    i(uVar);
                } else {
                    f(uVar);
                }
                uVar.f37784c.add(this);
                h(uVar);
                if (z10) {
                    d(this.f37743g, viewFindViewById, uVar);
                } else {
                    d(this.f37744h, viewFindViewById, uVar);
                }
            }
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            View view = arrayList2.get(i11);
            u uVar2 = new u(view);
            if (z10) {
                i(uVar2);
            } else {
                f(uVar2);
            }
            uVar2.f37784c.add(this);
            h(uVar2);
            if (z10) {
                d(this.f37743g, view, uVar2);
            } else {
                d(this.f37744h, view, uVar2);
            }
        }
    }

    public final void k(boolean z10) {
        if (z10) {
            this.f37743g.f37785a.clear();
            this.f37743g.f37786b.clear();
            this.f37743g.f37787c.a();
        } else {
            this.f37744h.f37785a.clear();
            this.f37744h.f37786b.clear();
            this.f37744h.f37787c.a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public n clone() {
        try {
            n nVar = (n) super.clone();
            nVar.f37754r = new ArrayList<>();
            nVar.f37743g = new v();
            nVar.f37744h = new v();
            nVar.f37747k = null;
            nVar.f37748l = null;
            return nVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator m(@NonNull ViewGroup viewGroup, u uVar, u uVar2) {
        return null;
    }

    public void n(ViewGroup viewGroup, v vVar, v vVar2, ArrayList<u> arrayList, ArrayList<u> arrayList2) {
        Animator animatorM;
        View view;
        Animator animator;
        u uVar;
        Animator animator2;
        u uVar2;
        p080f0.a<Animator, b> aVarQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            u uVar3 = arrayList.get(i10);
            u uVar4 = arrayList2.get(i10);
            if (uVar3 != null && !uVar3.f37784c.contains(this)) {
                uVar3 = null;
            }
            if (uVar4 != null && !uVar4.f37784c.contains(this)) {
                uVar4 = null;
            }
            if ((uVar3 != null || uVar4 != null) && ((uVar3 == null || uVar4 == null || t(uVar3, uVar4)) && (animatorM = m(viewGroup, uVar3, uVar4)) != null)) {
                if (uVar4 != null) {
                    String[] strArrR = r();
                    view = uVar4.f37783b;
                    if (strArrR != null && strArrR.length > 0) {
                        uVar2 = new u(view);
                        u uVar5 = vVar2.f37785a.get(view);
                        if (uVar5 != null) {
                            int i11 = 0;
                            while (i11 < strArrR.length) {
                                HashMap map = uVar2.f37782a;
                                Animator animator3 = animatorM;
                                String str = strArrR[i11];
                                map.put(str, uVar5.f37782a.get(str));
                                i11++;
                                animatorM = animator3;
                                strArrR = strArrR;
                            }
                        }
                        Animator animator4 = animatorM;
                        int i12 = aVarQ.f27214c;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= i12) {
                                animator2 = animator4;
                                break;
                            }
                            b bVar = aVarQ.get(aVarQ.g(i13));
                            if (bVar.f37759c != null && bVar.f37757a == view && bVar.f37758b.equals(this.f37737a) && bVar.f37759c.equals(uVar2)) {
                                animator2 = null;
                                break;
                            }
                            i13++;
                        }
                    } else {
                        animator2 = animatorM;
                        uVar2 = null;
                    }
                    animator = animator2;
                    uVar = uVar2;
                } else {
                    view = uVar3.f37783b;
                    animator = animatorM;
                    uVar = null;
                }
                if (animator != null) {
                    C c10 = y.f37791a;
                    aVarQ.put(animator, new b(view, this.f37737a, this, new H(viewGroup), uVar));
                    this.f37754r.add(animator);
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i14 = 0; i14 < sparseIntArray.size(); i14++) {
                Animator animator5 = this.f37754r.get(sparseIntArray.keyAt(i14));
                animator5.setStartDelay(animator5.getStartDelay() + (((long) sparseIntArray.valueAt(i14)) - Long.MAX_VALUE));
            }
        }
    }

    public final void o() {
        int i10 = this.f37750n - 1;
        this.f37750n = i10;
        if (i10 == 0) {
            ArrayList<d> arrayList = this.f37753q;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f37753q.clone();
                int size = arrayList2.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((d) arrayList2.get(i11)).c(this);
                }
            }
            for (int i12 = 0; i12 < this.f37743g.f37787c.g(); i12++) {
                View viewH = this.f37743g.f37787c.h(i12);
                if (viewH != null) {
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    viewH.setHasTransientState(false);
                }
            }
            for (int i13 = 0; i13 < this.f37744h.f37787c.g(); i13++) {
                View viewH2 = this.f37744h.f37787c.h(i13);
                if (viewH2 != null) {
                    WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                    viewH2.setHasTransientState(false);
                }
            }
            this.f37752p = true;
        }
    }

    public final u p(View view, boolean z10) {
        s sVar = this.f37745i;
        if (sVar != null) {
            return sVar.p(view, z10);
        }
        ArrayList<u> arrayList = z10 ? this.f37747k : this.f37748l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            u uVar = arrayList.get(i10);
            if (uVar == null) {
                return null;
            }
            if (uVar.f37783b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f37748l : this.f37747k).get(i10);
        }
        return null;
    }

    public String[] r() {
        return null;
    }

    public final u s(@NonNull View view, boolean z10) {
        s sVar = this.f37745i;
        if (sVar != null) {
            return sVar.s(view, z10);
        }
        return (z10 ? this.f37743g : this.f37744h).f37785a.get(view);
    }

    public boolean t(u uVar, u uVar2) {
        if (uVar == null || uVar2 == null) {
            return false;
        }
        String[] strArrR = r();
        HashMap map = uVar.f37782a;
        HashMap map2 = uVar2.f37782a;
        if (strArrR == null) {
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                Object obj2 = map2.get(str);
                if ((obj == null && obj2 == null) ? false : (obj == null || obj2 == null) ? true : !obj.equals(obj2)) {
                }
            }
            return false;
        }
        for (String str2 : strArrR) {
            Object obj3 = map.get(str2);
            Object obj4 = map2.get(str2);
            if (!((obj3 == null && obj4 == null) ? false : (obj3 == null || obj4 == null) ? true : !obj3.equals(obj4))) {
            }
        }
        return false;
        return true;
    }

    public final String toString() {
        return H("");
    }

    public final boolean u(View view) {
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f37741e;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f37742f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id2)) || arrayList2.contains(view);
    }

    public void v(ViewGroup viewGroup) {
        if (this.f37752p) {
            return;
        }
        ArrayList<Animator> arrayList = this.f37749m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).pause();
        }
        ArrayList<d> arrayList2 = this.f37753q;
        if (arrayList2 != null && arrayList2.size() > 0) {
            ArrayList arrayList3 = (ArrayList) this.f37753q.clone();
            int size2 = arrayList3.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((d) arrayList3.get(i10)).a();
            }
        }
        this.f37751o = true;
    }

    @NonNull
    public void w(@NonNull d dVar) {
        ArrayList<d> arrayList = this.f37753q;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.f37753q.size() == 0) {
            this.f37753q = null;
        }
    }

    @NonNull
    public void x(@NonNull View view) {
        this.f37742f.remove(view);
    }

    public void y(View view) {
        if (this.f37751o) {
            if (!this.f37752p) {
                ArrayList<Animator> arrayList = this.f37749m;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    arrayList.get(size).resume();
                }
                ArrayList<d> arrayList2 = this.f37753q;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ArrayList arrayList3 = (ArrayList) this.f37753q.clone();
                    int size2 = arrayList3.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        ((d) arrayList3.get(i10)).d();
                    }
                }
            }
            this.f37751o = false;
        }
    }

    public void z() {
        G();
        p080f0.a<Animator, b> aVarQ = q();
        for (Animator animator : this.f37754r) {
            if (aVarQ.containsKey(animator)) {
                G();
                if (animator != null) {
                    animator.addListener(new o(this, aVarQ));
                    long j10 = this.f37739c;
                    if (j10 >= 0) {
                        animator.setDuration(j10);
                    }
                    long j11 = this.f37738b;
                    if (j11 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j11);
                    }
                    TimeInterpolator timeInterpolator = this.f37740d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new p(this));
                    animator.start();
                }
            }
        }
        this.f37754r.clear();
        o();
    }
}
