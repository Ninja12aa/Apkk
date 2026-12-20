package p259q5;

import p227o5.C3125b;
import p243p5.h;

/* JADX INFO: renamed from: q5.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3230z extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35197b = "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.";

    public C3230z(String str) {
    }

    @Override // p243p5.h
    public final C3125b blockingConnect() {
        throw new UnsupportedOperationException(this.f35197b);
    }

    @Override // p243p5.h
    public final void connect() {
        throw new UnsupportedOperationException(this.f35197b);
    }

    @Override // p243p5.h
    public final void disconnect() {
        throw new UnsupportedOperationException(this.f35197b);
    }

    @Override // p243p5.h
    public final boolean g() {
        throw new UnsupportedOperationException(this.f35197b);
    }
}
