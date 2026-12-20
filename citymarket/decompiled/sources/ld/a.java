package ld;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import ld.g;
import ld.i;
import ld.j;

/* loaded from: classes3.dex */
public final class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private transient k f30587a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30588b;

    /* renamed from: c, reason: collision with root package name */
    private final List f30589c;

    /* renamed from: d, reason: collision with root package name */
    private int f30590d;

    /* renamed from: e, reason: collision with root package name */
    private u f30591e;

    /* renamed from: f, reason: collision with root package name */
    private List f30592f;

    /* renamed from: g, reason: collision with root package name */
    private Map f30593g;

    /* renamed from: h, reason: collision with root package name */
    private Stack f30594h;

    /* renamed from: i, reason: collision with root package name */
    private Map f30595i;

    /* renamed from: j, reason: collision with root package name */
    private int f30596j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f30597k;

    /* renamed from: l, reason: collision with root package name */
    private transient int f30598l;

    a(a aVar) {
        this.f30587a = new k(aVar.f30587a.d());
        this.f30588b = aVar.f30588b;
        this.f30590d = aVar.f30590d;
        this.f30591e = aVar.f30591e;
        ArrayList arrayList = new ArrayList();
        this.f30592f = arrayList;
        arrayList.addAll(aVar.f30592f);
        this.f30593g = new TreeMap();
        for (Integer num : aVar.f30593g.keySet()) {
            this.f30593g.put(num, (LinkedList) ((LinkedList) aVar.f30593g.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f30594h = stack;
        stack.addAll(aVar.f30594h);
        this.f30589c = new ArrayList();
        Iterator it = aVar.f30589c.iterator();
        while (it.hasNext()) {
            this.f30589c.add(((c) it.next()).clone());
        }
        this.f30595i = new TreeMap(aVar.f30595i);
        this.f30596j = aVar.f30596j;
        this.f30598l = aVar.f30598l;
        this.f30597k = aVar.f30597k;
    }

    private c a() {
        c cVar = null;
        for (c cVar2 : this.f30589c) {
            if (!cVar2.f() && cVar2.g() && (cVar == null || cVar2.b() < cVar.b() || (cVar2.b() == cVar.b() && cVar2.c() < cVar.c()))) {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    private void e(byte[] bArr, byte[] bArr2, j jVar) {
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        i iVar = (i) ((i.b) ((i.b) new i.b().g(jVar.b())).h(jVar.c())).l();
        g gVar = (g) ((g.b) ((g.b) new g.b().g(jVar.b())).h(jVar.c())).k();
        for (int i10 = 0; i10 < (1 << this.f30588b); i10++) {
            jVar = (j) ((j.b) ((j.b) ((j.b) new j.b().g(jVar.b())).h(jVar.c())).p(i10).n(jVar.e()).o(jVar.f()).f(jVar.a())).l();
            k kVar = this.f30587a;
            kVar.h(kVar.g(bArr2, jVar), bArr);
            n e10 = this.f30587a.e(jVar);
            iVar = (i) ((i.b) ((i.b) ((i.b) new i.b().g(iVar.b())).h(iVar.c())).n(i10).o(iVar.f()).p(iVar.g()).f(iVar.a())).l();
            u a10 = v.a(this.f30587a, e10, iVar);
            gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar.b())).h(gVar.c())).n(i10).f(gVar.a())).k();
            while (!this.f30594h.isEmpty() && ((u) this.f30594h.peek()).a() == a10.a()) {
                int a11 = i10 / (1 << a10.a());
                if (a11 == 1) {
                    this.f30592f.add(a10);
                }
                if (a11 == 3 && a10.a() < this.f30588b - this.f30590d) {
                    ((c) this.f30589c.get(a10.a())).h(a10);
                }
                if (a11 >= 3 && (a11 & 1) == 1 && a10.a() >= this.f30588b - this.f30590d && a10.a() <= this.f30588b - 2) {
                    if (this.f30593g.get(Integer.valueOf(a10.a())) == null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(a10);
                        this.f30593g.put(Integer.valueOf(a10.a()), linkedList);
                    } else {
                        ((LinkedList) this.f30593g.get(Integer.valueOf(a10.a()))).add(a10);
                    }
                }
                g gVar2 = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar.b())).h(gVar.c())).m(gVar.e()).n((gVar.f() - 1) / 2).f(gVar.a())).k();
                u b10 = v.b(this.f30587a, (u) this.f30594h.pop(), a10, gVar2);
                u uVar = new u(b10.a() + 1, b10.b());
                gVar = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar2.b())).h(gVar2.c())).m(gVar2.e() + 1).n(gVar2.f()).f(gVar2.a())).k();
                a10 = uVar;
            }
            this.f30594h.push(a10);
        }
        this.f30591e = (u) this.f30594h.pop();
    }

    private void f(byte[] bArr, byte[] bArr2, j jVar) {
        List list;
        Object removeFirst;
        if (jVar == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f30597k) {
            throw new IllegalStateException("index already used");
        }
        int i10 = this.f30596j;
        if (i10 > this.f30598l - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int b10 = a0.b(i10, this.f30588b);
        if (((this.f30596j >> (b10 + 1)) & 1) == 0 && b10 < this.f30588b - 1) {
            this.f30595i.put(Integer.valueOf(b10), this.f30592f.get(b10));
        }
        i iVar = (i) ((i.b) ((i.b) new i.b().g(jVar.b())).h(jVar.c())).l();
        g gVar = (g) ((g.b) ((g.b) new g.b().g(jVar.b())).h(jVar.c())).k();
        if (b10 == 0) {
            jVar = (j) ((j.b) ((j.b) ((j.b) new j.b().g(jVar.b())).h(jVar.c())).p(this.f30596j).n(jVar.e()).o(jVar.f()).f(jVar.a())).l();
            k kVar = this.f30587a;
            kVar.h(kVar.g(bArr2, jVar), bArr);
            this.f30592f.set(0, v.a(this.f30587a, this.f30587a.e(jVar), (i) ((i.b) ((i.b) ((i.b) new i.b().g(iVar.b())).h(iVar.c())).n(this.f30596j).o(iVar.f()).p(iVar.g()).f(iVar.a())).l()));
        } else {
            int i11 = b10 - 1;
            g gVar2 = (g) ((g.b) ((g.b) ((g.b) new g.b().g(gVar.b())).h(gVar.c())).m(i11).n(this.f30596j >> b10).f(gVar.a())).k();
            k kVar2 = this.f30587a;
            kVar2.h(kVar2.g(bArr2, jVar), bArr);
            u b11 = v.b(this.f30587a, (u) this.f30592f.get(i11), (u) this.f30595i.get(Integer.valueOf(i11)), gVar2);
            this.f30592f.set(b10, new u(b11.a() + 1, b11.b()));
            this.f30595i.remove(Integer.valueOf(i11));
            for (int i12 = 0; i12 < b10; i12++) {
                if (i12 < this.f30588b - this.f30590d) {
                    list = this.f30592f;
                    removeFirst = ((c) this.f30589c.get(i12)).d();
                } else {
                    list = this.f30592f;
                    removeFirst = ((LinkedList) this.f30593g.get(Integer.valueOf(i12))).removeFirst();
                }
                list.set(i12, removeFirst);
            }
            int min = Math.min(b10, this.f30588b - this.f30590d);
            for (int i13 = 0; i13 < min; i13++) {
                int i14 = this.f30596j + 1 + ((1 << i13) * 3);
                if (i14 < (1 << this.f30588b)) {
                    ((c) this.f30589c.get(i13)).e(i14);
                }
            }
        }
        for (int i15 = 0; i15 < ((this.f30588b - this.f30590d) >> 1); i15++) {
            c a10 = a();
            if (a10 != null) {
                a10.i(this.f30594h, this.f30587a, bArr, bArr2, jVar);
            }
        }
        this.f30596j++;
    }

    private void g() {
        if (this.f30592f == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.f30593g == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.f30594h == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.f30589c == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.f30595i == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!a0.l(this.f30588b, this.f30596j)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    protected int b() {
        return this.f30596j;
    }

    public int c() {
        return this.f30598l;
    }

    public a d(byte[] bArr, byte[] bArr2, j jVar) {
        return new a(this, bArr, bArr2, jVar);
    }

    public a h(nc.n nVar) {
        return new a(this, nVar);
    }

    private a(a aVar, nc.n nVar) {
        this.f30587a = new k(new m(nVar));
        this.f30588b = aVar.f30588b;
        this.f30590d = aVar.f30590d;
        this.f30591e = aVar.f30591e;
        ArrayList arrayList = new ArrayList();
        this.f30592f = arrayList;
        arrayList.addAll(aVar.f30592f);
        this.f30593g = new TreeMap();
        for (Integer num : aVar.f30593g.keySet()) {
            this.f30593g.put(num, (LinkedList) ((LinkedList) aVar.f30593g.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f30594h = stack;
        stack.addAll(aVar.f30594h);
        this.f30589c = new ArrayList();
        Iterator it = aVar.f30589c.iterator();
        while (it.hasNext()) {
            this.f30589c.add(((c) it.next()).clone());
        }
        this.f30595i = new TreeMap(aVar.f30595i);
        this.f30596j = aVar.f30596j;
        this.f30598l = aVar.f30598l;
        this.f30597k = aVar.f30597k;
        g();
    }

    private a(a aVar, byte[] bArr, byte[] bArr2, j jVar) {
        this.f30587a = new k(aVar.f30587a.d());
        this.f30588b = aVar.f30588b;
        this.f30590d = aVar.f30590d;
        this.f30591e = aVar.f30591e;
        ArrayList arrayList = new ArrayList();
        this.f30592f = arrayList;
        arrayList.addAll(aVar.f30592f);
        this.f30593g = new TreeMap();
        for (Integer num : aVar.f30593g.keySet()) {
            this.f30593g.put(num, (LinkedList) ((LinkedList) aVar.f30593g.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f30594h = stack;
        stack.addAll(aVar.f30594h);
        this.f30589c = new ArrayList();
        Iterator it = aVar.f30589c.iterator();
        while (it.hasNext()) {
            this.f30589c.add(((c) it.next()).clone());
        }
        this.f30595i = new TreeMap(aVar.f30595i);
        this.f30596j = aVar.f30596j;
        this.f30598l = aVar.f30598l;
        this.f30597k = false;
        f(bArr, bArr2, jVar);
    }

    private a(k kVar, int i10, int i11, int i12) {
        this.f30587a = kVar;
        this.f30588b = i10;
        this.f30598l = i12;
        this.f30590d = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i13 = i10 - i11;
            if (i13 % 2 == 0) {
                this.f30592f = new ArrayList();
                this.f30593g = new TreeMap();
                this.f30594h = new Stack();
                this.f30589c = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    this.f30589c.add(new c(i14));
                }
                this.f30595i = new TreeMap();
                this.f30596j = 0;
                this.f30597k = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    a(x xVar, int i10, int i11) {
        this(xVar.i(), xVar.b(), xVar.c(), i11);
        this.f30598l = i10;
        this.f30596j = i11;
        this.f30597k = true;
    }

    a(x xVar, byte[] bArr, byte[] bArr2, j jVar) {
        this(xVar.i(), xVar.b(), xVar.c(), (1 << xVar.b()) - 1);
        e(bArr, bArr2, jVar);
    }

    a(x xVar, byte[] bArr, byte[] bArr2, j jVar, int i10) {
        this(xVar.i(), xVar.b(), xVar.c(), (1 << xVar.b()) - 1);
        e(bArr, bArr2, jVar);
        while (this.f30596j < i10) {
            f(bArr, bArr2, jVar);
            this.f30597k = false;
        }
    }
}
