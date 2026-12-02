package com.huawei.hms.scankit.p;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Token.java */
/* loaded from: classes5.dex */
public abstract class i7 {
    static final i7 b = new a7(null, 0, 0);
    private final i7 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i7(i7 i7Var) {
        this.a = i7Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final i7 a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void a(r rVar, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final i7 b(int i, int i2) {
        return new q(this, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final i7 a(int i, int i2) {
        return new a7(this, i, i2);
    }
}
