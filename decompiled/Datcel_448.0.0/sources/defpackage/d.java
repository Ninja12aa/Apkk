package defpackage;

import D0.n;
import E0.l;
import J5.B;
import L6.a;
import R2.C;
import U4.e;
import Z6.b;
import Z6.f;
import java.util.List;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import w0.AbstractC1404c;
import x7.C1499h;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d f11415a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final C1499h f11416b = AbstractC1032b.D(new a(1));

    public static void a(d dVar, f binaryMessenger, final M6.a aVar) {
        dVar.getClass();
        k.f(binaryMessenger, "binaryMessenger");
        String str = StringUtils.EMPTY;
        if (StringUtils.EMPTY.length() > 0) {
            str = ".".concat(StringUtils.EMPTY);
        }
        String h9 = e.h("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.toggle", str);
        C1499h c1499h = f11416b;
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, h9, c1499h.getValue(), obj, 16);
        if (aVar != null) {
            final int i9 = 0;
            b9.F(new b() { // from class: c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List a2;
                    List a4;
                    AbstractActivityC0918A abstractActivityC0918A;
                    switch (i9) {
                        case 0:
                            M6.a aVar2 = aVar;
                            k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            k.d(obj3, "null cannot be cast to non-null type <root>.ToggleMessage");
                            try {
                                aVar2.a((b) obj3);
                                a2 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                a2 = AbstractC1404c.a(th);
                            }
                            c3.h(a2);
                            return;
                        default:
                            try {
                                n nVar = aVar.f4403a;
                                k.c(nVar);
                                abstractActivityC0918A = (AbstractActivityC0918A) nVar.f1314b;
                            } catch (Throwable th2) {
                                a4 = AbstractC1404c.a(th2);
                            }
                            if (abstractActivityC0918A == null) {
                                throw new l();
                            }
                            k.c(abstractActivityC0918A);
                            a4 = AbstractC1198l.m(new a(Boolean.valueOf((abstractActivityC0918A.getWindow().getAttributes().flags & 128) != 0)));
                            c3.h(a4);
                            return;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, e.h("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.isEnabled", str), c1499h.getValue(), obj, 16);
        if (aVar == null) {
            b10.F(null);
        } else {
            final int i10 = 1;
            b10.F(new b() { // from class: c
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List a2;
                    List a4;
                    AbstractActivityC0918A abstractActivityC0918A;
                    switch (i10) {
                        case 0:
                            M6.a aVar2 = aVar;
                            k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            k.d(obj3, "null cannot be cast to non-null type <root>.ToggleMessage");
                            try {
                                aVar2.a((b) obj3);
                                a2 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                a2 = AbstractC1404c.a(th);
                            }
                            c3.h(a2);
                            return;
                        default:
                            try {
                                n nVar = aVar.f4403a;
                                k.c(nVar);
                                abstractActivityC0918A = (AbstractActivityC0918A) nVar.f1314b;
                            } catch (Throwable th2) {
                                a4 = AbstractC1404c.a(th2);
                            }
                            if (abstractActivityC0918A == null) {
                                throw new l();
                            }
                            k.c(abstractActivityC0918A);
                            a4 = AbstractC1198l.m(new a(Boolean.valueOf((abstractActivityC0918A.getWindow().getAttributes().flags & 128) != 0)));
                            c3.h(a4);
                            return;
                    }
                }
            });
        }
    }
}
