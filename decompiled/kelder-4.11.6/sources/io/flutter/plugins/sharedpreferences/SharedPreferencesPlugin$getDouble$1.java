package io.flutter.plugins.sharedpreferences;

import I4.f;
import K4.c;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import X2.AbstractC0335v;
import android.content.Context;
import c5.InterfaceC0765t;
import f5.C;
import f5.InterfaceC1329e;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.u;

@e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1", f = "SharedPreferencesPlugin.kt", l = {188}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SharedPreferencesPlugin$getDouble$1 extends h implements p {
    final /* synthetic */ String $key;
    final /* synthetic */ u $value;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SharedPreferencesPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin$getDouble$1(String str, SharedPreferencesPlugin sharedPreferencesPlugin, u uVar, f fVar) {
        super(2, fVar);
        this.$key = str;
        this.this$0 = sharedPreferencesPlugin;
        this.$value = uVar;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        return new SharedPreferencesPlugin$getDouble$1(this.$key, this.this$0, this.$value, fVar);
    }

    @Override // R4.p
    public final Object invoke(InterfaceC0765t interfaceC0765t, f fVar) {
        return ((SharedPreferencesPlugin$getDouble$1) create(interfaceC0765t, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        Context context;
        u uVar;
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            final G0.e c6 = AbstractC0335v.c(this.$key);
            context = this.this$0.context;
            if (context == null) {
                l.k("context");
                throw null;
            }
            final InterfaceC1329e data = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData();
            final SharedPreferencesPlugin sharedPreferencesPlugin = this.this$0;
            InterfaceC1329e interfaceC1329e = new InterfaceC1329e() { // from class: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1

                /* renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements f5.f {
                    final /* synthetic */ G0.e $preferencesKey$inlined;
                    final /* synthetic */ f5.f $this_unsafeFlow;
                    final /* synthetic */ SharedPreferencesPlugin this$0;

                    @e(c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2", f = "SharedPreferencesPlugin.kt", l = {223}, m = "emit")
                    /* renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends c {
                        int I$0;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(f fVar) {
                            super(fVar);
                        }

                        @Override // K4.a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(f5.f fVar, G0.e eVar, SharedPreferencesPlugin sharedPreferencesPlugin) {
                        this.$this_unsafeFlow = fVar;
                        this.$preferencesKey$inlined = eVar;
                        this.this$0 = sharedPreferencesPlugin;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                    @Override // f5.f
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r5, I4.f r6) {
                        /*
                            r4 = this;
                            boolean r0 = r6 instanceof io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r6
                            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1 r0 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1 r0 = new io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r6)
                        L18:
                            java.lang.Object r6 = r0.result
                            J4.a r1 = J4.a.f2168S
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L37
                            if (r2 != r3) goto L2f
                            java.lang.Object r5 = r0.L$3
                            f5.f r5 = (f5.f) r5
                            java.lang.Object r5 = r0.L$1
                            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1$2$1 r5 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.AnonymousClass1) r5
                            X2.AbstractC0323t.b(r6)
                            goto L65
                        L2f:
                            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                            r5.<init>(r6)
                            throw r5
                        L37:
                            X2.AbstractC0323t.b(r6)
                            f5.f r6 = r4.$this_unsafeFlow
                            G0.g r5 = (G0.g) r5
                            G0.e r2 = r4.$preferencesKey$inlined
                            java.lang.Object r5 = r5.b(r2)
                            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin r2 = r4.this$0
                            io.flutter.plugins.sharedpreferences.SharedPreferencesListEncoder r2 = io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin.access$getListEncoder$p(r2)
                            java.lang.Object r5 = io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt.transformPref(r5, r2)
                            java.lang.Double r5 = (java.lang.Double) r5
                            r2 = 0
                            r0.L$0 = r2
                            r0.L$1 = r2
                            r0.L$2 = r2
                            r0.L$3 = r2
                            r2 = 0
                            r0.I$0 = r2
                            r0.label = r3
                            java.lang.Object r5 = r6.emit(r5, r0)
                            if (r5 != r1) goto L65
                            return r1
                        L65:
                            F4.p r5 = F4.p.f1660a
                            return r5
                        */
                        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$1$invokeSuspend$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, I4.f):java.lang.Object");
                    }
                }

                @Override // f5.InterfaceC1329e
                public Object collect(f5.f fVar, f fVar2) {
                    Object collect = InterfaceC1329e.this.collect(new AnonymousClass2(fVar, c6, sharedPreferencesPlugin), fVar2);
                    return collect == J4.a.f2168S ? collect : F4.p.f1660a;
                }
            };
            u uVar2 = this.$value;
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = uVar2;
            this.label = 1;
            Object e6 = C.e(interfaceC1329e, this);
            if (e6 == aVar) {
                return aVar;
            }
            uVar = uVar2;
            obj = e6;
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uVar = (u) this.L$2;
            AbstractC0323t.b(obj);
        }
        uVar.f10558S = obj;
        return F4.p.f1660a;
    }
}
