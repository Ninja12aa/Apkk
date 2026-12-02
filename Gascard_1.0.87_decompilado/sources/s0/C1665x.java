package s0;

import O2.C7;
import O2.J7;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import kotlin.jvm.functions.Function1;
import s5.C1678f;
import s5.C1686n;
import v0.C1827a;
import w5.EnumC1877a;
import x5.AbstractC1907g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1665x extends AbstractC1907g implements Function1 {

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ int f12743X;

    /* renamed from: Y, reason: collision with root package name */
    public int f12744Y;

    /* renamed from: Z, reason: collision with root package name */
    public Object f12745Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Object f12746a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1665x(Object obj, v5.e eVar, int i6) {
        super(1, eVar);
        this.f12743X = i6;
        this.f12746a0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    @Override // x5.AbstractC1901a
    public final Object h(Object obj) {
        Throwable th;
        X x6;
        FileInputStream fileInputStream;
        Throwable th2;
        switch (this.f12743X) {
            case 0:
                D d6 = (D) this.f12746a0;
                EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                int i6 = this.f12744Y;
                try {
                } catch (Throwable th3) {
                    W h6 = d6.h();
                    this.f12745Z = th3;
                    this.f12744Y = 2;
                    Integer a6 = h6.a();
                    if (a6 != enumC1877a) {
                        th = th3;
                        obj = a6;
                    } else {
                        return enumC1877a;
                    }
                }
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 == 2) {
                            th = (Throwable) this.f12745Z;
                            J7.b(obj);
                            x6 = new P(((Number) obj).intValue(), th);
                            return new C1678f(x6, Boolean.TRUE);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    J7.b(obj);
                } else {
                    J7.b(obj);
                    this.f12744Y = 1;
                    obj = D.f(d6, true, this);
                    if (obj == enumC1877a) {
                        return enumC1877a;
                    }
                }
                x6 = (X) obj;
                return new C1678f(x6, Boolean.TRUE);
            default:
                F f2 = (F) this.f12746a0;
                EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
                ?? r22 = this.f12744Y;
                v0.f fVar = v0.f.f13691a;
                try {
                    try {
                        try {
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                H1.h.b(r22, th4);
                                throw th5;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        if (f2.f12613a.exists()) {
                            FileInputStream fileInputStream2 = new FileInputStream(f2.f12613a);
                            try {
                                this.f12745Z = fileInputStream2;
                                this.f12744Y = 2;
                                C1827a a7 = fVar.a(fileInputStream2);
                                if (a7 != enumC1877a2) {
                                    fileInputStream = fileInputStream2;
                                    obj = a7;
                                } else {
                                    return enumC1877a2;
                                }
                            } catch (Throwable th6) {
                                fileInputStream = fileInputStream2;
                                th2 = th6;
                                try {
                                    throw th2;
                                } catch (Throwable th7) {
                                    H1.h.b(fileInputStream, th2);
                                    throw th7;
                                }
                            }
                        } else {
                            obj = new C1827a(true);
                        }
                    }
                    if (r22 != 0) {
                        if (r22 != 1) {
                            if (r22 == 2) {
                                fileInputStream = (FileInputStream) this.f12745Z;
                                try {
                                    J7.b(obj);
                                    H1.h.b(fileInputStream, null);
                                    return obj;
                                } catch (Throwable th8) {
                                    th2 = th8;
                                    throw th2;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        FileInputStream fileInputStream3 = (FileInputStream) this.f12745Z;
                        J7.b(obj);
                        r22 = fileInputStream3;
                    } else {
                        J7.b(obj);
                        FileInputStream fileInputStream4 = new FileInputStream(f2.f12613a);
                        this.f12745Z = fileInputStream4;
                        this.f12744Y = 1;
                        obj = fVar.a(fileInputStream4);
                        r22 = fileInputStream4;
                        if (obj == enumC1877a2) {
                            return enumC1877a2;
                        }
                    }
                    H1.h.b(r22, null);
                    return obj;
                } catch (Exception e5) {
                    if (e5 instanceof FileNotFoundException) {
                        throw C7.a(f2.f12613a.getParent(), (FileNotFoundException) e5);
                    }
                    throw e5;
                }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        v5.e eVar = (v5.e) obj;
        switch (this.f12743X) {
            case 0:
                return new C1665x((D) this.f12746a0, eVar, 0).h(C1686n.f12852a);
            default:
                return new C1665x((F) this.f12746a0, eVar, 1).h(C1686n.f12852a);
        }
    }
}
