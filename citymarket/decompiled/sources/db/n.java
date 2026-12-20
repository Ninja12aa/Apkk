package db;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class n extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final b f26430a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b bVar) {
        super("stream was reset: " + bVar);
        aa.k.f(bVar, "errorCode");
        this.f26430a = bVar;
    }
}
