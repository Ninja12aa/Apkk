package Q4;

import Z4.r;
import android.content.Context;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements B5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5441b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5442c;

    public /* synthetic */ d(int i9, Object obj, Object obj2) {
        this.f5440a = i9;
        this.f5441b = obj;
        this.f5442c = obj2;
    }

    @Override // B5.b
    public final Object get() {
        switch (this.f5440a) {
            case 0:
                i iVar = (i) this.f5441b;
                return new G5.a((Context) this.f5442c, iVar.h(), (y5.b) iVar.f5451d.a(y5.b.class));
            default:
                Z4.e eVar = (Z4.e) this.f5441b;
                eVar.getClass();
                Z4.a aVar = (Z4.a) this.f5442c;
                return aVar.f8131f.i(new r(aVar, eVar));
        }
    }
}
