package R4;

import B.z0;
import H.AbstractC0068c0;
import H.C;
import O2.A5;
import O2.N0;
import P5.AbstractC0603x;
import P5.E;
import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;
import t5.AbstractC1728g;
import t5.AbstractC1729h;
import v4.C1853a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ m f3925H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ z0 f3926L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C1853a f3927M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f3928Q;

    public /* synthetic */ f(m mVar, z0 z0Var, C1853a c1853a, Ref$ObjectRef ref$ObjectRef) {
        this.f3925H = mVar;
        this.f3926L = z0Var;
        this.f3927M = c1853a;
        this.f3928Q = ref$ObjectRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f0  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        int i6;
        boolean z3;
        int i7;
        C a6;
        boolean contains;
        List a7;
        C1853a c1853a = this.f3927M;
        int i8 = c1853a.f13840d;
        int i9 = c1853a.f13839c;
        List<s4.g> list = (List) obj;
        m mVar = this.f3925H;
        S4.c cVar = mVar.f3965r;
        S4.c cVar2 = S4.c.NO_DUPLICATES;
        z0 z0Var = this.f3926L;
        int i10 = 1;
        if (cVar == cVar2) {
            G5.i.c(list);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String s6 = ((s4.g) it.next()).f12832a.s();
                if (s6 != null) {
                    arrayList.add(s6);
                }
            }
            if (arrayList.size() <= 1) {
                a7 = AbstractC1729h.x(arrayList);
            } else {
                Object[] array = arrayList.toArray(new Comparable[0]);
                Comparable[] comparableArr = (Comparable[]) array;
                G5.i.f("<this>", comparableArr);
                if (comparableArr.length > 1) {
                    Arrays.sort(comparableArr);
                }
                a7 = AbstractC1728g.a(array);
            }
            if (a7.equals(mVar.f3959l)) {
                z0Var.close();
                return C1686n.f12852a;
            }
            if (!a7.isEmpty()) {
                mVar.f3959l = a7;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (s4.g gVar : list) {
            List list2 = mVar.f3963p;
            if (list2 == null) {
                G5.i.c(gVar);
                arrayList2.add(A5.b(gVar));
            } else {
                G5.i.c(gVar);
                Rect rect = gVar.f12833b;
                if (rect != null) {
                    try {
                        float f2 = z0Var.f346Z;
                        float f6 = z0Var.f345Y;
                        contains = new Rect(N0.a(((Number) list2.get(0)).floatValue() * f2), N0.a(((Number) list2.get(i10)).floatValue() * f6), N0.a(((Number) list2.get(2)).floatValue() * f2), N0.a(((Number) list2.get(3)).floatValue() * f6)).contains(rect);
                    } catch (IllegalArgumentException unused) {
                    }
                    if (contains) {
                        arrayList2.add(A5.b(gVar));
                    }
                    i10 = 1;
                }
                contains = false;
                if (contains) {
                }
                i10 = 1;
            }
        }
        if (arrayList2.isEmpty()) {
            z0Var.close();
        } else {
            V.b bVar = mVar.f3956h;
            if (bVar != null && (a6 = bVar.a()) != null) {
                i6 = ((AbstractC0068c0) a6).b();
            } else {
                i6 = 0;
            }
            if (i6 % 180 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z4 = mVar.f3967t;
            Ref$ObjectRef ref$ObjectRef = this.f3928Q;
            if (!z4) {
                o oVar = mVar.f3951c;
                if (z3) {
                    i7 = i9;
                } else {
                    i7 = i8;
                }
                Integer valueOf = Integer.valueOf(i7);
                if (!z3) {
                    i8 = i9;
                }
                oVar.c(arrayList2, null, valueOf, Integer.valueOf(i8));
                Bitmap bitmap = (Bitmap) ref$ObjectRef.f11428H;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                z0Var.close();
            } else {
                W5.f fVar = E.f3751a;
                AbstractC0603x.h(AbstractC0603x.a(W5.e.f5007M), new j(ref$ObjectRef, z0Var, mVar, arrayList2, null));
            }
        }
        return C1686n.f12852a;
    }
}
