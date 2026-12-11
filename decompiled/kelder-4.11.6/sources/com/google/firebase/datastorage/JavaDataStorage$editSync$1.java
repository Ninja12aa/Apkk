package com.google.firebase.datastorage;

import C0.InterfaceC0053j;
import G0.b;
import G0.g;
import I4.f;
import K4.e;
import K4.h;
import R4.l;
import R4.p;
import X2.AbstractC0323t;
import X2.AbstractC0341w;
import c5.InterfaceC0765t;

@e(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", f = "JavaDataStorage.kt", l = {220}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class JavaDataStorage$editSync$1 extends h implements p {
    final /* synthetic */ l $transform;
    int label;
    final /* synthetic */ JavaDataStorage this$0;

    @e(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends h implements p {
        final /* synthetic */ l $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(l lVar, f fVar) {
            super(2, fVar);
            this.$transform = lVar;
        }

        @Override // K4.a
        public final f create(Object obj, f fVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, fVar);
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
            this.$transform.invoke((b) this.L$0);
            return F4.p.f1660a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaDataStorage$editSync$1(JavaDataStorage javaDataStorage, l lVar, f fVar) {
        super(2, fVar);
        this.this$0 = javaDataStorage;
        this.$transform = lVar;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new JavaDataStorage$editSync$1(this.this$0, this.$transform, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((JavaDataStorage$editSync$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        ThreadLocal threadLocal;
        ThreadLocal threadLocal2;
        ThreadLocal threadLocal3;
        InterfaceC0053j interfaceC0053j;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        try {
            if (i5 == 0) {
                AbstractC0323t.b(obj);
                threadLocal2 = this.this$0.editLock;
                Object obj2 = threadLocal2.get();
                Boolean bool = Boolean.TRUE;
                if (kotlin.jvm.internal.l.a(obj2, bool)) {
                    throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                }
                threadLocal3 = this.this$0.editLock;
                threadLocal3.set(bool);
                interfaceC0053j = this.this$0.dataStore;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$transform, null);
                this.label = 1;
                obj = AbstractC0341w.a(interfaceC0053j, anonymousClass1, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0323t.b(obj);
            }
            return (g) obj;
        } finally {
            threadLocal = this.this$0.editLock;
            threadLocal.set(Boolean.FALSE);
        }
    }
}
