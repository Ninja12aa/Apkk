package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class L5 implements P5 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1166s5 f7723b = new C1166s5(4);

    /* renamed from: a, reason: collision with root package name */
    public final Object f7724a;

    public L5(P5... p5Arr) {
        this.f7724a = p5Arr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.P5
    public W5 a(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            P5 p52 = ((P5[]) this.f7724a)[i5];
            if (p52.b(cls)) {
                return p52.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.P5
    public boolean b(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            if (((P5[]) this.f7724a)[i5].b(cls)) {
                return true;
            }
        }
        return false;
    }

    public void c(int i5, Object obj, X5 x52) {
        C1104k5 c1104k5 = (C1104k5) this.f7724a;
        c1104k5.n(i5, 3);
        x52.h((AbstractC1032b5) obj, c1104k5.f7897a);
        c1104k5.n(i5, 4);
    }

    public void d(int i5, Object obj, X5 x52) {
        AbstractC1032b5 abstractC1032b5 = (AbstractC1032b5) obj;
        C1104k5 c1104k5 = (C1104k5) this.f7724a;
        c1104k5.p((i5 << 3) | 2);
        c1104k5.p(abstractC1032b5.a(x52));
        x52.h(abstractC1032b5, c1104k5.f7897a);
    }

    public L5() {
        U5 u5 = U5.f7778c;
        L5 l52 = new L5(C1166s5.f7958b, f7723b);
        Charset charset = F5.f7706a;
        this.f7724a = l52;
    }

    public L5(C1104k5 c1104k5) {
        Charset charset = F5.f7706a;
        this.f7724a = c1104k5;
        c1104k5.f7897a = this;
    }
}
