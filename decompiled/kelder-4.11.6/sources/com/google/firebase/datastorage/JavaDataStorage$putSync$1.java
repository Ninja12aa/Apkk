package com.google.firebase.datastorage;

import C0.InterfaceC0053j;
import G0.b;
import I4.f;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import X2.AbstractC0341w;
import c5.InterfaceC0765t;

@e(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", f = "JavaDataStorage.kt", l = {145}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class JavaDataStorage$putSync$1 extends h implements p {
    final /* synthetic */ G0.e $key;
    final /* synthetic */ T $value;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    @e(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends h implements p {
        final /* synthetic */ G0.e $key;
        final /* synthetic */ T $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(G0.e eVar, T t3, f fVar) {
            super(2, fVar);
            this.$key = eVar;
            this.$value = t3;
        }

        @Override // K4.a
        public final f create(Object obj, f fVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$key, this.$value, fVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // R4.p
        public final Object invoke(b bVar, f fVar) {
            return ((AnonymousClass1) create(bVar, fVar)).invokeSuspend(F4.p.f1660a);
        }

        @Override // K4.a
        public final Object invokeSuspend(Object obj) {
            J4.a aVar = J4.a.f2168S;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            ((b) this.L$0).e(this.$key, this.$value);
            return F4.p.f1660a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$putSync$1(JavaDataStorage javaDataStorage, G0.e eVar, T t3, f fVar) {
        super(2, fVar);
        this.this$0 = javaDataStorage;
        this.$key = eVar;
        this.$value = t3;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new JavaDataStorage$putSync$1(this.this$0, this.$key, this.$value, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((JavaDataStorage$putSync$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0053j interfaceC0053j;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return obj;
        }
        AbstractC0323t.b(obj);
        interfaceC0053j = this.this$0.dataStore;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$key, this.$value, null);
        this.label = 1;
        Object a3 = AbstractC0341w.a(interfaceC0053j, anonymousClass1, this);
        return a3 == aVar ? aVar : a3;
    }
}
