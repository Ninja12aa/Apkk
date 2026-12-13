package y7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import x7.C1502k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class v extends B7.h implements I7.p {

    /* renamed from: b, reason: collision with root package name */
    public Object f17871b;

    /* renamed from: c, reason: collision with root package name */
    public Iterator f17872c;

    /* renamed from: d, reason: collision with root package name */
    public int f17873d;

    /* renamed from: e, reason: collision with root package name */
    public int f17874e;

    /* renamed from: f, reason: collision with root package name */
    public int f17875f;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f17876t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Iterator f17877u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Iterator it, InterfaceC1572f interfaceC1572f) {
        super(interfaceC1572f);
        this.f17877u = it;
    }

    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        v vVar = new v(this.f17877u, interfaceC1572f);
        vVar.f17876t = obj;
        return vVar;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((O7.f) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        int i9;
        int i10;
        int i11;
        ArrayList arrayList;
        Iterator it;
        int i12;
        int i13;
        int i14;
        u uVar;
        Object[] array;
        boolean z8 = true;
        O7.f fVar = (O7.f) this.f17876t;
        A7.a aVar = A7.a.f168a;
        int i15 = this.f17875f;
        if (i15 == 0) {
            i9 = 1;
            p8.a.B(obj);
            Iterator it2 = this.f17877u;
            i10 = 0;
            i11 = 0;
            arrayList = new ArrayList(20);
            it = it2;
            i12 = 20;
        } else {
            if (i15 != 1) {
                if (i15 != 2) {
                    if (i15 == 3) {
                        int i16 = this.f17874e;
                        int i17 = this.f17873d;
                        Iterator it3 = this.f17872c;
                        u uVar2 = (u) this.f17871b;
                        p8.a.B(obj);
                        uVar2.w();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            int v9 = uVar2.v();
                            int i18 = uVar2.f17868b;
                            if (v9 == i18) {
                                throw new IllegalStateException("ring buffer is full");
                            }
                            int i19 = uVar2.f17869c;
                            boolean z9 = z8;
                            int i20 = uVar2.f17870d;
                            Object[] objArr = uVar2.f17867a;
                            objArr[(i19 + i20) % i18] = next;
                            uVar2.f17870d = i20 + 1;
                            if (uVar2.v() == i18) {
                                if (uVar2.f17870d >= 20) {
                                    ArrayList arrayList2 = new ArrayList(uVar2);
                                    this.f17876t = fVar;
                                    this.f17871b = uVar2;
                                    this.f17872c = it3;
                                    this.f17873d = i17;
                                    this.f17874e = i16;
                                    this.f17875f = 3;
                                    fVar.b(arrayList2, this);
                                    A7.a aVar2 = A7.a.f168a;
                                    return aVar;
                                }
                                int i21 = i18 + (i18 >> 1) + 1;
                                if (i21 > 20) {
                                    i21 = 20;
                                }
                                if (uVar2.f17869c == 0) {
                                    array = Arrays.copyOf(objArr, i21);
                                    kotlin.jvm.internal.k.e(array, "copyOf(...)");
                                } else {
                                    array = uVar2.toArray(new Object[i21]);
                                }
                                uVar2 = new u(array, uVar2.f17870d);
                            }
                            z8 = z9;
                        }
                        i13 = i16;
                        i14 = i17;
                        uVar = uVar2;
                    } else if (i15 == 4) {
                        i13 = this.f17874e;
                        i14 = this.f17873d;
                        uVar = (u) this.f17871b;
                        p8.a.B(obj);
                        uVar.w();
                    } else {
                        if (i15 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    if (uVar.f17870d > 20) {
                        ArrayList arrayList3 = new ArrayList(uVar);
                        this.f17876t = fVar;
                        this.f17871b = uVar;
                        this.f17872c = null;
                        this.f17873d = i14;
                        this.f17874e = i13;
                        this.f17875f = 4;
                        fVar.b(arrayList3, this);
                        A7.a aVar3 = A7.a.f168a;
                        return aVar;
                    }
                    if (!uVar.isEmpty()) {
                        this.f17876t = null;
                        this.f17871b = null;
                        this.f17872c = null;
                        this.f17873d = i14;
                        this.f17874e = i13;
                        this.f17875f = 5;
                        fVar.b(uVar, this);
                        A7.a aVar4 = A7.a.f168a;
                        return aVar;
                    }
                    return C1502k.f17666a;
                }
                p8.a.B(obj);
                return C1502k.f17666a;
            }
            i9 = 1;
            i10 = this.f17874e;
            int i22 = this.f17873d;
            Iterator it4 = this.f17872c;
            p8.a.B(obj);
            arrayList = new ArrayList(20);
            it = it4;
            i12 = i22;
            i11 = i10;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i10 > 0) {
                i10--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.f17876t = fVar;
                    this.f17871b = arrayList;
                    this.f17872c = it;
                    this.f17873d = i12;
                    this.f17874e = i11;
                    this.f17875f = i9;
                    fVar.b(arrayList, this);
                    A7.a aVar5 = A7.a.f168a;
                    return aVar;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.f17876t = null;
            this.f17871b = null;
            this.f17872c = null;
            this.f17873d = i12;
            this.f17874e = i11;
            this.f17875f = 2;
            fVar.b(arrayList, this);
            A7.a aVar6 = A7.a.f168a;
            return aVar;
        }
        return C1502k.f17666a;
    }
}
