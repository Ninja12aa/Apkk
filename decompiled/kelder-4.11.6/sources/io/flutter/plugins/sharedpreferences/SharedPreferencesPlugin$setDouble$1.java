package io.flutter.plugins.sharedpreferences;

import C0.InterfaceC0053j;
import I4.f;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import X2.AbstractC0341w;
import android.content.Context;
import c5.InterfaceC0765t;
import kotlin.jvm.internal.l;

@e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1", f = "SharedPreferencesPlugin.kt", l = {107}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SharedPreferencesPlugin$setDouble$1 extends h implements p {
    final /* synthetic */ String $key;
    final /* synthetic */ double $value;
    Object L$0;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    @e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1", f = "SharedPreferencesPlugin.kt", l = {}, m = "invokeSuspend")
    /* renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends h implements p {
        final /* synthetic */ G0.e $doubleKey;
        final /* synthetic */ double $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(G0.e eVar, double d4, f fVar) {
            super(2, fVar);
            this.$doubleKey = eVar;
            this.$value = d4;
        }

        @Override // K4.a
        public final f create(Object obj, f fVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$doubleKey, this.$value, fVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // R4.p
        public final Object invoke(G0.b bVar, f fVar) {
            return ((AnonymousClass1) create(bVar, fVar)).invokeSuspend(F4.p.f1660a);
        }

        @Override // K4.a
        public final Object invokeSuspend(Object obj) {
            G0.b bVar = (G0.b) this.L$0;
            J4.a aVar = J4.a.f2168S;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            bVar.e(this.$doubleKey, new Double(this.$value));
            return F4.p.f1660a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$setDouble$1(String str, SharedPreferencesPlugin sharedPreferencesPlugin, double d4, f fVar) {
        super(2, fVar);
        this.$key = str;
        this.this$0 = sharedPreferencesPlugin;
        this.$value = d4;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new SharedPreferencesPlugin$setDouble$1(this.$key, this.this$0, this.$value, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((SharedPreferencesPlugin$setDouble$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        Context context;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            String name = this.$key;
            l.f(name, "name");
            G0.e eVar = new G0.e(name);
            context = this.this$0.context;
            if (context == null) {
                l.k("context");
                throw null;
            }
            InterfaceC0053j sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(eVar, this.$value, null);
            this.L$0 = null;
            this.label = 1;
            if (AbstractC0341w.a(sharedPreferencesDataStore, anonymousClass1, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        return F4.p.f1660a;
    }
}
