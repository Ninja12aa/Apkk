package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.Future;
import r3.C1696A;
import r3.InterfaceC1721z;

/* renamed from: com.google.android.gms.internal.measurement.p7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0928p7 implements InterfaceC1721z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7497a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B6 f7498b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7499c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7500d;

    public /* synthetic */ C0928p7(B6 b6, int i5, ArrayList arrayList) {
        this.f7498b = b6;
        this.f7500d = i5;
        this.f7499c = arrayList;
    }

    @Override // r3.InterfaceC1721z
    public final ListenableFuture apply(Object obj) {
        switch (this.f7497a) {
            case 0:
                B6 b6 = this.f7498b;
                b6.getClass();
                int i5 = this.f7500d;
                ArrayList arrayList = new ArrayList(i5);
                for (int i6 = 0; i6 < i5; i6++) {
                    if (((Boolean) r3.K.b((Future) this.f7499c.get(i6))).booleanValue()) {
                        ((n3.h) b6.f6753b).get(i6).getClass();
                        throw new ClassCastException();
                    }
                }
                n3.h p6 = n3.h.p(arrayList);
                H1.v vVar = new H1.v(2);
                r3.B b2 = new r3.B(p6, true);
                b2.f11608f0 = new C1696A(b2, vVar);
                b2.s();
                return b2;
            default:
                B6 b62 = this.f7498b;
                b62.getClass();
                ArrayList arrayList2 = this.f7499c;
                n3.h p7 = n3.h.p(arrayList2);
                G2 a3 = X7.a(new B2.q(b62, (M) obj, this.f7500d, arrayList2));
                r3.B b4 = new r3.B(p7, false);
                b4.f11608f0 = new C1696A(b4, a3, (r3.S) b62.f6754c);
                b4.s();
                return b4;
        }
    }

    public /* synthetic */ C0928p7(B6 b6, ArrayList arrayList, int i5) {
        this.f7498b = b6;
        this.f7499c = arrayList;
        this.f7500d = i5;
    }
}
