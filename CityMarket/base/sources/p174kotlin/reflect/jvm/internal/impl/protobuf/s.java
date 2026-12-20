package p174kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends p174kotlin.reflect.jvm.internal.impl.protobuf.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f32496h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p174kotlin.reflect.jvm.internal.impl.protobuf.c f32499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32502g;

    /* JADX INFO: compiled from: RopeByteString.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<p174kotlin.reflect.jvm.internal.impl.protobuf.c> f32503a;

        private b() {
            this.f32503a = new Stack<>();
        }

        public final void a(p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar) {
            if (!cVar.g()) {
                if (!(cVar instanceof s)) {
                    String strValueOf = String.valueOf(cVar.getClass());
                    throw new IllegalArgumentException(p246p8.a.h("Has a new type of ByteString been created? Found ", strValueOf, new StringBuilder(strValueOf.length() + 49)));
                }
                s sVar = (s) cVar;
                a(sVar.f32498c);
                a(sVar.f32499d);
                return;
            }
            int size = cVar.size();
            int[] iArr = s.f32496h;
            int iBinarySearch = Arrays.binarySearch(iArr, size);
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i10 = iArr[iBinarySearch + 1];
            Stack<p174kotlin.reflect.jvm.internal.impl.protobuf.c> stack = this.f32503a;
            if (stack.isEmpty() || stack.peek().size() >= i10) {
                stack.push(cVar);
                return;
            }
            int i11 = iArr[iBinarySearch];
            p174kotlin.reflect.jvm.internal.impl.protobuf.c cVarPop = stack.pop();
            while (true) {
                if (stack.isEmpty() || stack.peek().size() >= i11) {
                    break;
                } else {
                    cVarPop = new s(stack.pop(), cVarPop);
                }
            }
            s sVar2 = new s(cVarPop, cVar);
            while (!stack.isEmpty()) {
                int[] iArr2 = s.f32496h;
                int iBinarySearch2 = Arrays.binarySearch(iArr2, sVar2.f32497b);
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
                }
                if (stack.peek().size() >= iArr2[iBinarySearch2 + 1]) {
                    break;
                } else {
                    sVar2 = new s(stack.pop(), sVar2);
                }
            }
            stack.push(sVar2);
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    public static class c implements Iterator<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<s> f32504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f32505b;

        private c(p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar) {
            this.f32504a = new Stack<>();
            while (cVar instanceof s) {
                s sVar = (s) cVar;
                this.f32504a.push(sVar);
                cVar = sVar.f32498c;
            }
            this.f32505b = (o) cVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o next() {
            o oVar;
            o oVar2 = this.f32505b;
            if (oVar2 == null) {
                throw new NoSuchElementException();
            }
            do {
                Stack<s> stack = this.f32504a;
                if (stack.isEmpty()) {
                    oVar = null;
                    break;
                }
                p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = stack.pop().f32499d;
                while (cVar instanceof s) {
                    s sVar = (s) cVar;
                    stack.push(sVar);
                    cVar = sVar.f32498c;
                }
                oVar = (o) cVar;
            } while (oVar.size() == 0);
            this.f32505b = oVar;
            return oVar2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32505b != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: RopeByteString.java */
    public class d implements kotlin.reflect.jvm.internal.impl.protobuf.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f32506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.reflect.jvm.internal.impl.protobuf.c.a f32507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32508c;

        private d(s sVar) {
            c cVar = new c(sVar);
            this.f32506a = cVar;
            this.f32507b = cVar.next().iterator();
            this.f32508c = sVar.f32497b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.protobuf.c.a
        public final byte c() {
            if (!this.f32507b.hasNext()) {
                this.f32507b = this.f32506a.next().iterator();
            }
            this.f32508c--;
            return this.f32507b.c();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f32508c > 0;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(c());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f32496h = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f32496h;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    private s(p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar, p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar2) {
        this.f32502g = 0;
        this.f32498c = cVar;
        this.f32499d = cVar2;
        int size = cVar.size();
        this.f32500e = size;
        this.f32497b = cVar2.size() + size;
        this.f32501f = Math.max(cVar.f(), cVar2.f()) + 1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Code duplicated, block: B:22:0x0080  */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code duplicated, block: B:25:0x0093  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7 A[LOOP:0: B:29:0x00c1->B:31:0x00c7, LOOP_END] */
    public static p174kotlin.reflect.jvm.internal.impl.protobuf.c y(p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar, p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar2) {
        Stack<p174kotlin.reflect.jvm.internal.impl.protobuf.c> stack;
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar3;
        int iF;
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar4;
        s sVar = cVar instanceof s ? (s) cVar : null;
        if (cVar2.size() == 0) {
            return cVar;
        }
        if (cVar.size() != 0) {
            int size = cVar2.size() + cVar.size();
            if (size < 128) {
                int size2 = cVar.size();
                int size3 = cVar2.size();
                byte[] bArr = new byte[size2 + size3];
                cVar.d(0, bArr, 0, size2);
                cVar2.d(0, bArr, size2, size3);
                return new o(bArr);
            }
            if (sVar != null) {
                p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar5 = sVar.f32499d;
                if (cVar2.size() + cVar5.size() < 128) {
                    int size4 = cVar5.size();
                    int size5 = cVar2.size();
                    byte[] bArr2 = new byte[size4 + size5];
                    cVar5.d(0, bArr2, 0, size4);
                    cVar2.d(0, bArr2, size4, size5);
                    cVar2 = new s(sVar.f32498c, new o(bArr2));
                } else if (sVar != null) {
                    cVar3 = sVar.f32498c;
                    iF = cVar3.f();
                    cVar4 = sVar.f32499d;
                    if (iF > cVar4.f()) {
                        if (sVar.f32501f > cVar2.f()) {
                            cVar2 = new s(cVar3, new s(cVar4, cVar2));
                        } else {
                            if (size >= f32496h[Math.max(cVar.f(), cVar2.f()) + 1]) {
                                return new s(cVar, cVar2);
                            }
                            b bVar = new b();
                            bVar.a(cVar);
                            bVar.a(cVar2);
                            stack = bVar.f32503a;
                            cVar2 = stack.pop();
                            while (!stack.isEmpty()) {
                                cVar2 = new s(stack.pop(), cVar2);
                            }
                        }
                    } else {
                        if (size >= f32496h[Math.max(cVar.f(), cVar2.f()) + 1]) {
                            return new s(cVar, cVar2);
                        }
                        b bVar2 = new b();
                        bVar2.a(cVar);
                        bVar2.a(cVar2);
                        stack = bVar2.f32503a;
                        cVar2 = stack.pop();
                        while (!stack.isEmpty()) {
                            cVar2 = new s(stack.pop(), cVar2);
                        }
                    }
                } else {
                    if (size >= f32496h[Math.max(cVar.f(), cVar2.f()) + 1]) {
                        return new s(cVar, cVar2);
                    }
                    b bVar3 = new b();
                    bVar3.a(cVar);
                    bVar3.a(cVar2);
                    stack = bVar3.f32503a;
                    cVar2 = stack.pop();
                    while (!stack.isEmpty()) {
                        cVar2 = new s(stack.pop(), cVar2);
                    }
                }
            } else if (sVar != null) {
                cVar3 = sVar.f32498c;
                iF = cVar3.f();
                cVar4 = sVar.f32499d;
                if (iF > cVar4.f()) {
                    if (sVar.f32501f > cVar2.f()) {
                        cVar2 = new s(cVar3, new s(cVar4, cVar2));
                    } else {
                        if (size >= f32496h[Math.max(cVar.f(), cVar2.f()) + 1]) {
                            return new s(cVar, cVar2);
                        }
                        b bVar4 = new b();
                        bVar4.a(cVar);
                        bVar4.a(cVar2);
                        stack = bVar4.f32503a;
                        cVar2 = stack.pop();
                        while (!stack.isEmpty()) {
                            cVar2 = new s(stack.pop(), cVar2);
                        }
                    }
                } else {
                    if (size >= f32496h[Math.max(cVar.f(), cVar2.f()) + 1]) {
                        return new s(cVar, cVar2);
                    }
                    b bVar5 = new b();
                    bVar5.a(cVar);
                    bVar5.a(cVar2);
                    stack = bVar5.f32503a;
                    cVar2 = stack.pop();
                    while (!stack.isEmpty()) {
                        cVar2 = new s(stack.pop(), cVar2);
                    }
                }
            } else {
                if (size >= f32496h[Math.max(cVar.f(), cVar2.f()) + 1]) {
                    return new s(cVar, cVar2);
                }
                b bVar6 = new b();
                bVar6.a(cVar);
                bVar6.a(cVar2);
                stack = bVar6.f32503a;
                cVar2 = stack.pop();
                while (!stack.isEmpty()) {
                    cVar2 = new s(stack.pop(), cVar2);
                }
            }
        }
        return cVar2;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void e(int i10, byte[] bArr, int i11, int i12) {
        int i13 = i10 + i12;
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f32498c;
        int i14 = this.f32500e;
        if (i13 <= i14) {
            cVar.e(i10, bArr, i11, i12);
            return;
        }
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f32499d;
        if (i10 >= i14) {
            cVar2.e(i10 - i14, bArr, i11, i12);
            return;
        }
        int i15 = i14 - i10;
        cVar.e(i10, bArr, i11, i15);
        cVar2.e(0, bArr, i11 + i15, i12 - i15);
    }

    public final boolean equals(Object obj) {
        int iT;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p174kotlin.reflect.jvm.internal.impl.protobuf.c)) {
            return false;
        }
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = (p174kotlin.reflect.jvm.internal.impl.protobuf.c) obj;
        int size = cVar.size();
        int i10 = this.f32497b;
        if (i10 != size) {
            return false;
        }
        if (i10 == 0) {
            return true;
        }
        if (this.f32502g != 0 && (iT = cVar.t()) != 0 && this.f32502g != iT) {
            return false;
        }
        c cVar2 = new c(this);
        o next = cVar2.next();
        c cVar3 = new c(cVar);
        o next2 = cVar3.next();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int size2 = next.size() - i11;
            int size3 = next2.size() - i12;
            int iMin = Math.min(size2, size3);
            if (!(i11 == 0 ? next.y(next2, i12, iMin) : next2.y(next, i11, iMin))) {
                return false;
            }
            i13 += iMin;
            if (i13 >= i10) {
                if (i13 == i10) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size2) {
                next = cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
            if (iMin == size3) {
                next2 = cVar3.next();
                i12 = 0;
            } else {
                i12 += iMin;
            }
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int f() {
        return this.f32501f;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean g() {
        return this.f32497b >= f32496h[this.f32501f];
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final boolean h() {
        int iS = this.f32498c.s(0, 0, this.f32500e);
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f32499d;
        return cVar.s(iS, 0, cVar.size()) == 0;
    }

    public final int hashCode() {
        int iQ = this.f32502g;
        if (iQ == 0) {
            int i10 = this.f32497b;
            iQ = q(i10, 0, i10);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f32502g = iQ;
        }
        return iQ;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c, java.lang.Iterable
    /* JADX INFO: renamed from: i */
    public final kotlin.reflect.jvm.internal.impl.protobuf.c.a iterator() {
        return new d();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int q(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f32498c;
        int i14 = this.f32500e;
        if (i13 <= i14) {
            return cVar.q(i10, i11, i12);
        }
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f32499d;
        if (i11 >= i14) {
            return cVar2.q(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return cVar2.q(cVar.q(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int s(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f32498c;
        int i14 = this.f32500e;
        if (i13 <= i14) {
            return cVar.s(i10, i11, i12);
        }
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f32499d;
        if (i11 >= i14) {
            return cVar2.s(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return cVar2.s(cVar.s(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int size() {
        return this.f32497b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final int t() {
        return this.f32502g;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final String v() {
        byte[] bArr;
        int i10 = this.f32497b;
        if (i10 == 0) {
            bArr = i.f32484a;
        } else {
            byte[] bArr2 = new byte[i10];
            e(0, bArr2, 0, i10);
            bArr = bArr2;
        }
        return new String(bArr, "UTF-8");
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.protobuf.c
    public final void x(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar = this.f32498c;
        int i13 = this.f32500e;
        if (i12 <= i13) {
            cVar.x(outputStream, i10, i11);
            return;
        }
        p174kotlin.reflect.jvm.internal.impl.protobuf.c cVar2 = this.f32499d;
        if (i10 >= i13) {
            cVar2.x(outputStream, i10 - i13, i11);
            return;
        }
        int i14 = i13 - i10;
        cVar.x(outputStream, i10, i14);
        cVar2.x(outputStream, 0, i11 - i14);
    }
}
