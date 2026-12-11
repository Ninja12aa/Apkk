package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.t5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1173t5 implements Cloneable {

    /* renamed from: S, reason: collision with root package name */
    public final AbstractC1208y5 f7963S;

    /* renamed from: T, reason: collision with root package name */
    public AbstractC1208y5 f7964T;

    public AbstractC1173t5(AbstractC1208y5 abstractC1208y5) {
        this.f7963S = abstractC1208y5;
        if (abstractC1208y5.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f7964T = (AbstractC1208y5) abstractC1208y5.i(4, null);
    }

    public final AbstractC1208y5 b() {
        AbstractC1208y5 e6 = e();
        if (AbstractC1208y5.f(e6, true)) {
            return e6;
        }
        throw new C1041c6();
    }

    public final Object clone() {
        AbstractC1173t5 abstractC1173t5 = (AbstractC1173t5) this.f7963S.i(5, null);
        abstractC1173t5.f7964T = e();
        return abstractC1173t5;
    }

    public AbstractC1208y5 e() {
        if (!this.f7964T.g()) {
            return this.f7964T;
        }
        AbstractC1208y5 abstractC1208y5 = this.f7964T;
        abstractC1208y5.getClass();
        U5.f7778c.a(abstractC1208y5.getClass()).f(abstractC1208y5);
        abstractC1208y5.c();
        return this.f7964T;
    }

    public /* bridge */ AbstractC1032b5 f() {
        return e();
    }

    public final void g() {
        if (this.f7964T.g()) {
            return;
        }
        h();
    }

    public void h() {
        AbstractC1208y5 abstractC1208y5 = (AbstractC1208y5) this.f7963S.i(4, null);
        U5.f7778c.a(abstractC1208y5.getClass()).e(abstractC1208y5, this.f7964T);
        this.f7964T = abstractC1208y5;
    }
}
