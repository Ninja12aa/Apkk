package io.flutter.plugins.sharedpreferences;

import I4.f;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;

@e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SharedPreferencesPlugin$dataStoreSetString$2 extends h implements p {
    final /* synthetic */ G0.e $stringKey;
    final /* synthetic */ String $value;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$dataStoreSetString$2(G0.e eVar, String str, f fVar) {
        super(2, fVar);
        this.$stringKey = eVar;
        this.$value = str;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        SharedPreferencesPlugin$dataStoreSetString$2 sharedPreferencesPlugin$dataStoreSetString$2 = new SharedPreferencesPlugin$dataStoreSetString$2(this.$stringKey, this.$value, fVar);
        sharedPreferencesPlugin$dataStoreSetString$2.L$0 = obj;
        return sharedPreferencesPlugin$dataStoreSetString$2;
    }

    @Override // R4.p
    public final Object invoke(G0.b bVar, f fVar) {
        return ((SharedPreferencesPlugin$dataStoreSetString$2) create(bVar, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        G0.b bVar = (G0.b) this.L$0;
        J4.a aVar = J4.a.f2168S;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0323t.b(obj);
        bVar.e(this.$stringKey, this.$value);
        return F4.p.f1660a;
    }
}
