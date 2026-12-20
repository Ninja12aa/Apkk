package p107gc;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class T2 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Z0 f27984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f27986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f27987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f27988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TreeMap f27989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Stack<Y2> f27990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TreeMap f27991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f27993j;

    private T2(T2 t10, byte[] bArr, byte[] bArr2, C2728e3 c2728e3) {
        this.f27984a = t10.f27984a;
        this.f27985b = t10.f27985b;
        this.f27987d = t10.f27987d;
        this.f27988e = new ArrayList(t10.f27988e);
        this.f27989f = t10.f27989f;
        this.f27990g = (Stack) t10.f27990g.clone();
        this.f27986c = t10.f27986c;
        this.f27991h = new TreeMap((Map) t10.f27991h);
        this.f27992i = t10.f27992i;
        c(bArr, bArr2, c2728e3);
        t10.f27993j = true;
    }

    private T2(Z0 z10, int i10, int i11) {
        this.f27984a = z10;
        this.f27985b = i10;
        this.f27987d = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i12 = i10 - i11;
            if (i12 % 2 == 0) {
                this.f27988e = new ArrayList();
                this.f27989f = new TreeMap();
                this.f27990g = new Stack<>();
                this.f27986c = new ArrayList();
                for (int i13 = 0; i13 < i12; i13++) {
                    this.f27986c.add(new C2752i3(i13));
                }
                this.f27991h = new TreeMap();
                this.f27992i = 0;
                this.f27993j = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    public T2(C2817t3 c2817t3, int i10) {
        this(c2817t3.f28427a, c2817t3.f28428b, c2817t3.f28429c);
        this.f27992i = i10;
        this.f27993j = true;
    }

    public T2(C2817t3 c2817t3, byte[] bArr, byte[] bArr2, C2728e3 c2728e3) {
        this(c2817t3.f28427a, c2817t3.f28428b, c2817t3.f28429c);
        b(bArr, bArr2, c2728e3);
    }

    public T2(C2817t3 c2817t3, byte[] bArr, byte[] bArr2, C2728e3 c2728e3, int i10) {
        this(c2817t3.f28427a, c2817t3.f28428b, c2817t3.f28429c);
        b(bArr, bArr2, c2728e3);
        while (this.f27992i < i10) {
            c(bArr, bArr2, c2728e3);
            this.f27993j = false;
        }
    }

    public final T2 a(byte[] bArr, byte[] bArr2, C2728e3 c2728e3) {
        return new T2(this, bArr, bArr2, c2728e3);
    }

    public final void b(byte[] bArr, byte[] bArr2, C2728e3 c2728e3) {
        int i10;
        C2728e3 c2728e4 = c2728e3;
        if (c2728e4 == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        l5.b bVar = new l5.b();
        int i11 = c2728e4.f27939a;
        bVar.f27944b = i11;
        long j10 = c2728e4.f27940b;
        bVar.f27945c = j10;
        l5 l5Var = (l5) bVar.a();
        D.b bVar2 = new D.b();
        bVar2.f27944b = i11;
        bVar2.f27945c = j10;
        D d10 = (D) bVar2.a();
        int i12 = 0;
        while (true) {
            int i13 = this.f27985b;
            int i14 = 1 << i13;
            Stack<Y2> stack = this.f27990g;
            if (i12 >= i14) {
                stack.pop();
                return;
            }
            C2728e3.b bVar3 = new C2728e3.b();
            bVar3.f27944b = c2728e4.f27939a;
            bVar3.f27945c = c2728e4.f27940b;
            bVar3.f28221e = i12;
            bVar3.f28222f = c2728e4.f28219f;
            bVar3.f28223g = c2728e4.f28220g;
            bVar3.f27946d = c2728e4.f27942d;
            C2728e3 c2728e5 = (C2728e3) bVar3.a();
            Z0 z10 = this.f27984a;
            z10.b(z10.d(bArr2, c2728e5), bArr);
            C2780n1 c2780n1A = this.f27984a.a(c2728e5);
            l5.b bVar4 = new l5.b();
            bVar4.f27944b = l5Var.f27939a;
            bVar4.f27945c = l5Var.f27940b;
            bVar4.f28333e = i12;
            bVar4.f28334f = l5Var.f28331f;
            bVar4.f28335g = l5Var.f28332g;
            bVar4.f27946d = l5Var.f27942d;
            l5Var = (l5) bVar4.a();
            Y2 y2A = C2740g3.a(this.f27984a, c2780n1A, l5Var);
            D.b bVar5 = new D.b();
            bVar5.f27944b = d10.f27939a;
            bVar5.f27945c = d10.f27940b;
            bVar5.f27652f = i12;
            bVar5.f27946d = d10.f27942d;
            d10 = (D) bVar5.a();
            while (!stack.isEmpty()) {
                int i15 = stack.peek().f28102a;
                int i16 = y2A.f28102a;
                if (i15 != i16) {
                    break;
                }
                int iFloor = (int) Math.floor(i12 / (1 << i16));
                if (iFloor == 1) {
                    this.f27988e.add(y2A.clone());
                }
                int i17 = this.f27987d;
                int i18 = y2A.f28102a;
                if (iFloor != 3 || i18 >= i13 - i17) {
                    i10 = 3;
                } else {
                    C2752i3 c2752i3 = (C2752i3) this.f27986c.get(i18);
                    Y2 y2Clone = y2A.clone();
                    c2752i3.f28268a = y2Clone;
                    int i19 = y2Clone.f28102a;
                    c2752i3.f28270c = i19;
                    if (i19 == c2752i3.f28269b) {
                        c2752i3.f28273f = true;
                    }
                    i10 = 3;
                }
                if (iFloor >= i10 && (iFloor & 1) == 1 && i18 >= i13 - i17 && i18 <= i13 - 2) {
                    Integer numValueOf = Integer.valueOf(i18);
                    TreeMap treeMap = this.f27989f;
                    if (treeMap.get(numValueOf) == null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(y2A.clone());
                        treeMap.put(Integer.valueOf(i18), linkedList);
                    } else {
                        ((LinkedList) treeMap.get(Integer.valueOf(i18))).add(y2A.clone());
                    }
                }
                D.b bVar6 = new D.b();
                bVar6.f27944b = d10.f27939a;
                bVar6.f27945c = d10.f27940b;
                bVar6.f27651e = d10.f27649e;
                bVar6.f27652f = (d10.f27650f - 1) / 2;
                bVar6.f27946d = d10.f27942d;
                D d11 = (D) bVar6.a();
                Y2 y2B = C2740g3.b(this.f27984a, stack.pop(), y2A, d11);
                y2A = new Y2(y2B.f28102a + 1, C2852z2.o(y2B.f28103b));
                D.b bVar7 = new D.b();
                bVar7.f27944b = d11.f27939a;
                bVar7.f27945c = d11.f27940b;
                bVar7.f27651e = d11.f27649e + 1;
                bVar7.f27652f = d11.f27650f;
                bVar7.f27946d = d11.f27942d;
                d10 = (D) bVar7.a();
                c2728e5 = c2728e5;
            }
            stack.push(y2A);
            i12++;
            c2728e4 = c2728e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x018a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0185  */
    /* JADX WARN: Code duplicated, block: B:44:0x0190  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x023f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0337  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x033d -> B:88:0x034a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void c(byte[] r20, byte[] r21, p107gc.C2728e3 r22) {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p107gc.T2.c(byte[], byte[], gc.e3):void");
    }
}
