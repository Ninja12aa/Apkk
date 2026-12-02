package s0;

import O2.C7;
import O2.J7;
import P5.AbstractC0603x;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1641A extends AbstractC1907g implements Function1 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12584X = 0;

    /* renamed from: Y, reason: collision with root package name */
    public int f12585Y;

    /* renamed from: Z, reason: collision with root package name */
    public final /* synthetic */ Object f12586Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f12587a0;

    /* renamed from: b0, reason: collision with root package name */
    public Object f12588b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ Object f12589c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1641A(Ref$ObjectRef ref$ObjectRef, D d6, G5.p pVar, v5.e eVar) {
        super(1, eVar);
        this.f12588b0 = ref$ObjectRef;
        this.f12586Z = d6;
        this.f12589c0 = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d0  */
    /* JADX WARN: Type inference failed for: r7v2, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // x5.AbstractC1901a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        G5.p pVar;
        C1646d c1646d;
        Object obj2;
        int i6;
        FileOutputStream fileOutputStream;
        Throwable th;
        FileOutputStream fileOutputStream2;
        switch (this.f12584X) {
            case 0:
                G5.p pVar2 = (G5.p) this.f12589c0;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.f12588b0;
                D d6 = (D) this.f12586Z;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i7 = this.f12585Y;
                try {
                } catch (C1645c unused) {
                    Object obj3 = ref$ObjectRef2.f11428H;
                    this.f12587a0 = pVar2;
                    this.f12585Y = 3;
                    obj = d6.j(obj3, true, this);
                    if (obj == enumC1877a) {
                        return enumC1877a;
                    }
                }
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 == 3) {
                                pVar2 = (G5.p) ((Serializable) this.f12587a0);
                                J7.b(obj);
                                pVar2.f1131H = ((Number) obj).intValue();
                                return C1686n.f12852a;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        pVar = (G5.p) ((Serializable) this.f12587a0);
                        J7.b(obj);
                        pVar.f1131H = ((Number) obj).intValue();
                        return C1686n.f12852a;
                    }
                    ref$ObjectRef = (Ref$ObjectRef) ((Serializable) this.f12587a0);
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    this.f12587a0 = ref$ObjectRef2;
                    this.f12585Y = 1;
                    obj = d6.i(this);
                    if (obj != enumC1877a) {
                        ref$ObjectRef = ref$ObjectRef2;
                    } else {
                        return enumC1877a;
                    }
                }
                ref$ObjectRef.f11428H = obj;
                W h6 = d6.h();
                this.f12587a0 = pVar2;
                this.f12585Y = 2;
                obj = h6.a();
                if (obj != enumC1877a) {
                    pVar = pVar2;
                    pVar.f1131H = ((Number) obj).intValue();
                    return C1686n.f12852a;
                }
                return enumC1877a;
            case 1:
                D d7 = (D) this.f12586Z;
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                int i8 = this.f12585Y;
                if (i8 != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 == 3) {
                                Object obj4 = this.f12587a0;
                                J7.b(obj);
                                return obj4;
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c1646d = (C1646d) this.f12587a0;
                        J7.b(obj);
                        obj2 = c1646d.f12671b;
                        if (obj2 == null) {
                            i6 = obj2.hashCode();
                        } else {
                            i6 = 0;
                        }
                        if (i6 != c1646d.f12672c) {
                            if (!G5.i.a(c1646d.f12671b, obj)) {
                                this.f12587a0 = obj;
                                this.f12585Y = 3;
                                if (d7.j(obj, true, this) == enumC1877a2) {
                                    return enumC1877a2;
                                }
                            }
                            return obj;
                        }
                        throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                    }
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    this.f12585Y = 1;
                    obj = D.f(d7, true, this);
                    if (obj == enumC1877a2) {
                        return enumC1877a2;
                    }
                }
                c1646d = (C1646d) obj;
                v5.j jVar = (v5.j) this.f12588b0;
                T5.d dVar = new T5.d((Function2) this.f12589c0, c1646d, (v5.e) null);
                this.f12587a0 = c1646d;
                this.f12585Y = 2;
                obj = AbstractC0603x.o(jVar, dVar, this);
                if (obj == enumC1877a2) {
                    return enumC1877a2;
                }
                obj2 = c1646d.f12671b;
                if (obj2 == null) {
                }
                if (i6 != c1646d.f12672c) {
                }
            default:
                File file = ((L) this.f12586Z).f12613a;
                EnumC1877a enumC1877a3 = EnumC1877a.COROUTINE_SUSPENDED;
                int i9 = this.f12585Y;
                C1686n c1686n = C1686n.f12852a;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fileOutputStream2 = (FileOutputStream) this.f12588b0;
                        fileOutputStream = (FileOutputStream) this.f12587a0;
                        try {
                            J7.b(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                H1.h.b(fileOutputStream, th);
                                throw th3;
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    J7.b(obj);
                    try {
                        FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                        Object obj5 = this.f12589c0;
                        try {
                            v0.f fVar = v0.f.f13691a;
                            Z z3 = new Z(fileOutputStream3);
                            this.f12587a0 = fileOutputStream3;
                            this.f12588b0 = fileOutputStream3;
                            this.f12585Y = 1;
                            fVar.b(obj5, z3);
                            if (c1686n != enumC1877a3) {
                                fileOutputStream2 = fileOutputStream3;
                                fileOutputStream = fileOutputStream2;
                            } else {
                                return enumC1877a3;
                            }
                        } catch (Throwable th4) {
                            fileOutputStream = fileOutputStream3;
                            th = th4;
                            throw th;
                        }
                    } catch (Exception e5) {
                        if (e5 instanceof FileNotFoundException) {
                            throw C7.a(file.getParent(), (FileNotFoundException) e5);
                        }
                        throw e5;
                    }
                }
                fileOutputStream2.getFD().sync();
                H1.h.b(fileOutputStream, null);
                return c1686n;
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [x5.g, kotlin.jvm.functions.Function2] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        v5.e eVar = (v5.e) obj;
        switch (this.f12584X) {
            case 0:
                return new C1641A((Ref$ObjectRef) this.f12588b0, (D) this.f12586Z, (G5.p) this.f12589c0, eVar).h(C1686n.f12852a);
            case 1:
                return new C1641A((D) this.f12586Z, (v5.j) this.f12588b0, (Function2) this.f12589c0, eVar).h(C1686n.f12852a);
            default:
                return new C1641A((L) this.f12586Z, this.f12589c0, eVar).h(C1686n.f12852a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1641A(D d6, v5.j jVar, Function2 function2, v5.e eVar) {
        super(1, eVar);
        this.f12586Z = d6;
        this.f12588b0 = jVar;
        this.f12589c0 = (AbstractC1907g) function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1641A(L l4, Object obj, v5.e eVar) {
        super(1, eVar);
        this.f12586Z = l4;
        this.f12589c0 = obj;
    }
}
