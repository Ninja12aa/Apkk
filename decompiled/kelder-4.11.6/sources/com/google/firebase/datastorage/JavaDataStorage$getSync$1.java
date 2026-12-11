package com.google.firebase.datastorage;

import C0.InterfaceC0053j;
import G0.g;
import I4.f;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import c5.InterfaceC0765t;
import f5.C;
import f5.InterfaceC1329e;

@e(c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", f = "JavaDataStorage.kt", l = {104}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class JavaDataStorage$getSync$1 extends h implements p {
    final /* synthetic */ T $defaultValue;
    final /* synthetic */ G0.e $key;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$getSync$1(JavaDataStorage javaDataStorage, G0.e eVar, T t3, f fVar) {
        super(2, fVar);
        this.this$0 = javaDataStorage;
        this.$key = eVar;
        this.$defaultValue = t3;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new JavaDataStorage$getSync$1(this.this$0, this.$key, this.$defaultValue, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((JavaDataStorage$getSync$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0053j interfaceC0053j;
        Object b2;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            interfaceC0053j = this.this$0.dataStore;
            InterfaceC1329e data = interfaceC0053j.getData();
            this.label = 1;
            obj = C.e(data, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        g gVar = (g) obj;
        return (gVar == null || (b2 = gVar.b(this.$key)) == null) ? this.$defaultValue : b2;
    }
}
