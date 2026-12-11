package W2;

import X2.P4;
import Y2.X7;
import com.google.firebase.inject.Provider;
import j2.C1467c;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Provider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m2.o f3607b;

    public /* synthetic */ r(m2.o oVar, int i5) {
        this.f3606a = i5;
        this.f3607b = oVar;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        switch (this.f3606a) {
            case 0:
                return this.f3607b.a("FIREBASE_ML_SDK", new C1467c("json"), new E1.g(13));
            case 1:
                return this.f3607b.a("FIREBASE_ML_SDK", new C1467c("proto"), new u(12));
            case 2:
                return this.f3607b.a("FIREBASE_ML_SDK", new C1467c("json"), P4.f3711W);
            case 3:
                return this.f3607b.a("FIREBASE_ML_SDK", new C1467c("proto"), P4.f3710V);
            case 4:
                return this.f3607b.a("FIREBASE_ML_SDK", new C1467c("json"), new X7(3));
            default:
                return this.f3607b.a("FIREBASE_ML_SDK", new C1467c("proto"), new X7(2));
        }
    }
}
