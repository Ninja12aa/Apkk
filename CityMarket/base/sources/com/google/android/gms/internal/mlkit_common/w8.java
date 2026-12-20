package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import com.google.android.datatransport.Priority;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class w8 implements InterfaceC2058g8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p261q7.n f19101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p261q7.n f19102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i8 f19103c;

    public w8(Context context, i8 i8Var) {
        this.f19103c = i8Var;
        V4.a aVar = V4.a.f8501e;
        X4.r.b(context);
        final X4.o oVarC = X4.r.a().c(aVar);
        if (V4.a.f8500d.contains(U4.c.a("json"))) {
            this.f19101a = new p261q7.n(new N7.b() { // from class: com.google.android.gms.internal.mlkit_common.t8
                @Override // N7.b
                public final Object get() {
                    return oVarC.a("FIREBASE_ML_SDK", U4.c.a("json"), new U4.h() { // from class: com.google.android.gms.internal.mlkit_common.v8
                        @Override // U4.h
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f19102b = new p261q7.n(new N7.b() { // from class: com.google.android.gms.internal.mlkit_common.u8
            @Override // N7.b
            public final Object get() {
                return oVarC.a("FIREBASE_ML_SDK", U4.c.a("proto"), new U4.h() { // from class: com.google.android.gms.internal.mlkit_common.s8
                    @Override // U4.h
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static U4.a b(i8 i8Var, InterfaceC2048f8 interfaceC2048f8) {
        byte[] bArrA;
        int iA = i8Var.a();
        r8 r8Var = (r8) interfaceC2048f8;
        r8Var.f18930b.f18574i = Boolean.valueOf(1 == (iA ^ 1));
        B7 b10 = r8Var.f18930b;
        b10.f18572g = Boolean.FALSE;
        D7 d10 = new D7(b10, null);
        D5 d11 = r8Var.f18929a;
        d11.f18597a = d10;
        try {
            C8.a();
            if (iA == 0) {
                F5 f10 = new F5(d11, null);
                I7.e eVar = new I7.e();
                A4.f18561a.configure(eVar);
                eVar.f2936d = true;
                bArrA = new I7.d(eVar).a(f10).getBytes("utf-8");
            } else {
                F5 f11 = new F5(d11, null);
                F f12 = new F();
                A4.f18561a.configure(f12);
                bArrA = new G(new HashMap(f12.f18619a), new HashMap(f12.f18620b), f12.f18621c).a(f11);
            }
            return new U4.a(null, bArrA, Priority.VERY_LOW, null, null);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC2058g8
    public final void a(InterfaceC2048f8 interfaceC2048f8) {
        i8 i8Var = this.f19103c;
        if (i8Var.a() != 0) {
            ((U4.i) this.f19102b.get()).b(b(i8Var, interfaceC2048f8));
            return;
        }
        p261q7.n nVar = this.f19101a;
        if (nVar != null) {
            ((U4.i) nVar.get()).b(b(i8Var, interfaceC2048f8));
        }
    }
}
