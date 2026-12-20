package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z7 extends AbstractC2068h8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f18759d;

    public final C2008b8 a() {
        String str;
        if (this.f18759d == 3 && (str = this.f18756a) != null) {
            return new C2008b8(str, this.f18757b, this.f18758c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f18756a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f18759d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f18759d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
