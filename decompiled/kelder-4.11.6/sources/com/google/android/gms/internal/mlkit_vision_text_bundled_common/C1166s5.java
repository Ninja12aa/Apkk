package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.s5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1166s5 implements P5 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1166s5 f7958b = new C1166s5(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7959a;

    public /* synthetic */ C1166s5(int i5) {
        this.f7959a = i5;
    }

    public static final N5 c(Object obj, Object obj2) {
        N5 n5 = (N5) obj;
        N5 n52 = (N5) obj2;
        if (!n52.isEmpty()) {
            if (!n5.f7727S) {
                if (n5.isEmpty()) {
                    n5 = new N5();
                } else {
                    N5 n53 = new N5(n5);
                    n53.f7727S = true;
                    n5 = n53;
                }
            }
            n5.b();
            if (!n52.isEmpty()) {
                n5.putAll(n52);
            }
        }
        return n5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.P5
    public W5 a(Class cls) {
        switch (this.f7959a) {
            case 0:
                if (!AbstractC1208y5.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (W5) AbstractC1208y5.l(cls.asSubclass(AbstractC1208y5.class)).i(3, null);
                } catch (Exception e6) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e6);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.P5
    public boolean b(Class cls) {
        switch (this.f7959a) {
            case 0:
                return AbstractC1208y5.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
