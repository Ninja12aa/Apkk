package p107gc;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: renamed from: gc.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2796q extends o5 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f28378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28379b;

    public AbstractC2796q() {
        this.f28378a = new Vector();
        this.f28379b = false;
    }

    public AbstractC2796q(B3 b10, boolean z10) {
        this.f28378a = new Vector();
        this.f28379b = false;
        for (int i10 = 0; i10 != b10.f27639a.size(); i10++) {
            this.f28378a.addElement(b10.a(i10));
        }
        if (z10) {
            s();
        }
    }

    public AbstractC2796q(InterfaceC2823u3 interfaceC2823u3) {
        Vector vector = new Vector();
        this.f28378a = vector;
        this.f28379b = false;
        vector.addElement(interfaceC2823u3);
    }

    public AbstractC2796q(InterfaceC2823u3[] interfaceC2823u3Arr, boolean z10) {
        this.f28378a = new Vector();
        this.f28379b = false;
        for (int i10 = 0; i10 != interfaceC2823u3Arr.length; i10++) {
            this.f28378a.addElement(interfaceC2823u3Arr[i10]);
        }
        if (z10) {
            s();
        }
    }

    @Override // p107gc.o5
    public final boolean g(o5 o5Var) {
        if (!(o5Var instanceof AbstractC2796q)) {
            return false;
        }
        AbstractC2796q abstractC2796q = (AbstractC2796q) o5Var;
        if (this.f28378a.size() != abstractC2796q.f28378a.size()) {
            return false;
        }
        Enumeration enumerationElements = this.f28378a.elements();
        Enumeration enumerationElements2 = abstractC2796q.f28378a.elements();
        while (enumerationElements.hasMoreElements()) {
            InterfaceC2823u3 interfaceC2823u3 = (InterfaceC2823u3) enumerationElements.nextElement();
            if (interfaceC2823u3 == null) {
                interfaceC2823u3 = E4.f27693a;
            }
            InterfaceC2823u3 interfaceC2823u4 = (InterfaceC2823u3) enumerationElements2.nextElement();
            if (interfaceC2823u4 == null) {
                interfaceC2823u4 = E4.f27693a;
            }
            o5 o5VarC = interfaceC2823u3.c();
            o5 o5VarC2 = interfaceC2823u4.c();
            if (o5VarC != o5VarC2 && !o5VarC.equals(o5VarC2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p107gc.o5, p107gc.B4
    public final int hashCode() {
        Enumeration enumerationElements = this.f28378a.elements();
        int size = this.f28378a.size();
        while (enumerationElements.hasMoreElements()) {
            Object obj = (InterfaceC2823u3) enumerationElements.nextElement();
            if (obj == null) {
                obj = E4.f27693a;
            }
            size = (size * 17) ^ obj.hashCode();
        }
        return size;
    }

    @Override // p107gc.o5
    public final boolean i() {
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC2823u3> iterator() {
        InterfaceC2823u3[] interfaceC2823u3Arr = new InterfaceC2823u3[this.f28378a.size()];
        for (int i10 = 0; i10 != this.f28378a.size(); i10++) {
            interfaceC2823u3Arr[i10] = (InterfaceC2823u3) this.f28378a.elementAt(i10);
        }
        return new C2761k0.a(interfaceC2823u3Arr);
    }

    @Override // p107gc.o5
    public final o5 p() {
        if (this.f28379b) {
            C2772m c2772m = new C2772m();
            c2772m.f28378a = this.f28378a;
            return c2772m;
        }
        Vector vector = new Vector();
        for (int i10 = 0; i10 != this.f28378a.size(); i10++) {
            vector.addElement(this.f28378a.elementAt(i10));
        }
        C2772m c2772m2 = new C2772m();
        c2772m2.f28378a = vector;
        c2772m2.s();
        return c2772m2;
    }

    @Override // p107gc.o5
    public final o5 q() {
        E0 e10 = new E0();
        e10.f28378a = this.f28378a;
        return e10;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void s() {
        /*
            r15 = this;
            java.lang.String r0 = "cannot encode object added to SET"
            java.lang.String r1 = "DER"
            boolean r2 = r15.f28379b
            if (r2 != 0) goto L8b
            r2 = 1
            r15.f28379b = r2
            java.util.Vector r3 = r15.f28378a
            int r3 = r3.size()
            if (r3 <= r2) goto L8b
            java.util.Vector r3 = r15.f28378a
            int r3 = r3.size()
            int r3 = r3 - r2
            r4 = r2
        L1b:
            if (r4 == 0) goto L8b
            java.util.Vector r4 = r15.f28378a
            r5 = 0
            java.lang.Object r4 = r4.elementAt(r5)
            gc.u3 r4 = (p107gc.InterfaceC2823u3) r4
            gc.o5 r4 = r4.c()     // Catch: java.io.IOException -> L85
            byte[] r4 = r4.b(r1)     // Catch: java.io.IOException -> L85
            r7 = r4
            r4 = r5
            r6 = r4
            r8 = r6
        L32:
            if (r8 == r3) goto L82
            java.util.Vector r9 = r15.f28378a
            int r10 = r8 + 1
            java.lang.Object r9 = r9.elementAt(r10)
            gc.u3 r9 = (p107gc.InterfaceC2823u3) r9
            gc.o5 r9 = r9.c()     // Catch: java.io.IOException -> L7c
            byte[] r9 = r9.b(r1)     // Catch: java.io.IOException -> L7c
            int r11 = r7.length
            int r12 = r9.length
            int r11 = java.lang.Math.min(r11, r12)
            r12 = r5
        L4d:
            if (r12 == r11) goto L5f
            r13 = r7[r12]
            r14 = r9[r12]
            if (r13 == r14) goto L5c
            r11 = r13 & 255(0xff, float:3.57E-43)
            r12 = r14 & 255(0xff, float:3.57E-43)
            if (r11 >= r12) goto L64
            goto L62
        L5c:
            int r12 = r12 + 1
            goto L4d
        L5f:
            int r12 = r7.length
            if (r11 != r12) goto L64
        L62:
            r7 = r9
            goto L7a
        L64:
            java.util.Vector r4 = r15.f28378a
            java.lang.Object r4 = r4.elementAt(r8)
            java.util.Vector r6 = r15.f28378a
            java.lang.Object r9 = r6.elementAt(r10)
            r6.setElementAt(r9, r8)
            java.util.Vector r6 = r15.f28378a
            r6.setElementAt(r4, r10)
            r6 = r2
            r4 = r8
        L7a:
            r8 = r10
            goto L32
        L7c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L82:
            r3 = r4
            r4 = r6
            goto L1b
        L85:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p107gc.AbstractC2796q.s():void");
    }

    public final String toString() {
        return this.f28378a.toString();
    }
}
