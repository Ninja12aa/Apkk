package x4;

import u1.C1279b;

/* renamed from: x4.S, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1457S {

    /* renamed from: a, reason: collision with root package name */
    public static final C1279b f17509a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1279b f17510b;

    static {
        try {
            f17509a = new C1279b(AbstractC1458T.class.getDeclaredField("map"));
            try {
                f17510b = new C1279b(AbstractC1458T.class.getDeclaredField("size"));
            } catch (NoSuchFieldException e9) {
                throw new AssertionError(e9);
            }
        } catch (NoSuchFieldException e10) {
            throw new AssertionError(e10);
        }
    }
}
