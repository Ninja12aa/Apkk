package C0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: C0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0052i extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public Iterator f642S;

    /* renamed from: T, reason: collision with root package name */
    public E0.d f643T;

    /* renamed from: U, reason: collision with root package name */
    public Object f644U;

    /* renamed from: V, reason: collision with root package name */
    public int f645V;

    /* renamed from: W, reason: collision with root package name */
    public /* synthetic */ Object f646W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ List f647X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ ArrayList f648Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0052i(List list, ArrayList arrayList, I4.f fVar) {
        super(2, fVar);
        this.f647X = list;
        this.f648Y = arrayList;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        C0052i c0052i = new C0052i(this.f647X, this.f648Y, fVar);
        c0052i.f646W = obj;
        return c0052i;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0052i) create(obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r10.f645V
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.util.Iterator r1 = r10.f642S
            java.lang.Object r4 = r10.f646W
            java.util.List r4 = (java.util.List) r4
            X2.AbstractC0323t.b(r11)
            goto L3c
        L16:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1e:
            java.lang.Object r1 = r10.f644U
            E0.d r4 = r10.f643T
            java.util.Iterator r5 = r10.f642S
            java.lang.Object r6 = r10.f646W
            java.util.List r6 = (java.util.List) r6
            X2.AbstractC0323t.b(r11)
            r9 = r6
            r6 = r4
            r4 = r9
            goto L5e
        L2f:
            X2.AbstractC0323t.b(r11)
            java.lang.Object r11 = r10.f646W
            java.util.List r1 = r10.f647X
            java.util.Iterator r1 = r1.iterator()
            java.util.ArrayList r4 = r10.f648Y
        L3c:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L95
            java.lang.Object r5 = r1.next()
            E0.d r5 = (E0.d) r5
            r10.f646W = r4
            r10.f642S = r1
            r10.f643T = r5
            r10.f644U = r11
            r10.f645V = r3
            java.lang.Object r6 = r5.a(r11, r10)
            if (r6 != r0) goto L59
            goto L90
        L59:
            r9 = r1
            r1 = r11
            r11 = r6
            r6 = r5
            r5 = r9
        L5e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L93
            C0.h r11 = new C0.h
            r7 = 0
            r11.<init>(r6, r7)
            r4.add(r11)
            r10.f646W = r4
            r10.f642S = r5
            r10.f643T = r7
            r10.f644U = r7
            r10.f645V = r2
            E0.f r11 = new E0.f
            F4.l r7 = r6.f1240e
            java.lang.Object r7 = r7.getValue()
            android.content.SharedPreferences r7 = (android.content.SharedPreferences) r7
            java.util.LinkedHashSet r8 = r6.f1241f
            r11.<init>(r7, r8)
            F0.j r6 = r6.f1237b
            java.lang.Object r11 = r6.invoke(r11, r1, r10)
            if (r11 != r0) goto L91
        L90:
            return r0
        L91:
            r1 = r5
            goto L3c
        L93:
            r11 = r1
            goto L91
        L95:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0052i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
