package com.google.android.play.integrity.internal;

/* compiled from: com.google.android.play:integrity@@1.2.0 */
/* loaded from: classes3.dex */
public final class aj implements ai {

    /* renamed from: a, reason: collision with root package name */
    private static final aj f55a = new aj(null);
    private final Object b;

    private aj(Object obj) {
        this.b = obj;
    }

    public static ai b(Object obj) {
        if (obj != null) {
            return new aj(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.integrity.internal.al
    public final Object a() {
        return this.b;
    }
}
