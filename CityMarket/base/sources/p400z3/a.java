package p400z3;

import A3.i;
import B3.c;
import B3.d;
import B3.e;
import B3.f;
import E3.b;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f38222b;

    public /* synthetic */ a(b bVar, int i10) {
        this.f38221a = i10;
        this.f38222b = bVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = this.f38222b;
        switch (this.f38221a) {
            case 0:
                int i10 = b.f38223w;
                a aVar = new a(bVar, 1);
                Context applicationContext = bVar.f38224b.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                return new i(aVar, applicationContext);
            case 1:
                return bVar.f38225c;
            case 2:
                Application application = bVar.f38224b;
                b bVarG = bVar.g();
                Object value = bVar.f38234l.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return new p241p3.b(application, bVarG, (SharedPreferences) value, bVar.c(), (C3.a) bVar.f38239q.getValue(), (B3.b) bVar.f38240r.getValue(), bVar.a(), new B3.a(), (c) bVar.f38241s.getValue(), (f) bVar.f38242t.getValue(), (e) bVar.f38243u.getValue(), (d) bVar.f38244v.getValue());
            default:
                int i11 = b.f38223w;
                return new b(bVar.c());
        }
    }
}
