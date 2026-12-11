package E0;

import F.r;
import M.p;
import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import n1.C1630b;
import o1.InterfaceC1660a;

/* loaded from: classes.dex */
public final class a extends m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1229S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f1230T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f1231U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i5, Object obj, Object obj2) {
        super(0);
        this.f1229S = i5;
        this.f1230T = obj;
        this.f1231U = obj2;
    }

    @Override // R4.a
    public final Object invoke() {
        switch (this.f1229S) {
            case 0:
                SharedPreferences sharedPreferences = ((Context) this.f1230T).getSharedPreferences((String) this.f1231U, 0);
                l.e(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
                return sharedPreferences;
            case 1:
                Context applicationContext = (Context) this.f1230T;
                l.e(applicationContext, "applicationContext");
                String name = ((F0.b) this.f1231U).f1474a;
                l.f(name, "name");
                return r.a(applicationContext, name.concat(".preferences_pb"));
            default:
                ((InterfaceC1660a) ((C1630b) this.f1230T).f11286c).b((p) this.f1231U);
                return F4.p.f1660a;
        }
    }
}
