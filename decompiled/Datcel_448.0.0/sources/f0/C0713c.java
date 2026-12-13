package f0;

import B7.i;
import I7.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: f0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0713c extends i implements p {

    /* renamed from: a, reason: collision with root package name */
    public int f11918a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f11919b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f11920c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0713c(p pVar, InterfaceC1572f interfaceC1572f) {
        super(2, interfaceC1572f);
        this.f11920c = (i) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [B7.i, I7.p] */
    @Override // B7.a
    public final InterfaceC1572f create(Object obj, InterfaceC1572f interfaceC1572f) {
        C0713c c0713c = new C0713c(this.f11920c, interfaceC1572f);
        c0713c.f11919b = obj;
        return c0713c;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C0713c) create((C0712b) obj, (InterfaceC1572f) obj2)).invokeSuspend(C1502k.f17666a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [B7.i, I7.p] */
    @Override // B7.a
    public final Object invokeSuspend(Object obj) {
        A7.a aVar = A7.a.f168a;
        int i9 = this.f11918a;
        if (i9 == 0) {
            p8.a.B(obj);
            C0712b c0712b = (C0712b) this.f11919b;
            this.f11918a = 1;
            obj = this.f11920c.invoke(c0712b, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p8.a.B(obj);
        }
        C0712b c0712b2 = (C0712b) obj;
        k.d(c0712b2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
        ((AtomicBoolean) c0712b2.f11917b.f8461b).set(true);
        return c0712b2;
    }
}
