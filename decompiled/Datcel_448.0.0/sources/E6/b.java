package E6;

import Z6.q;
import com.dexterous.flutterlocalnotifications.h;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class b implements d, h {

    /* renamed from: a, reason: collision with root package name */
    public final q f2085a;

    @Override // E6.d
    public void b(Serializable serializable) {
        this.f2085a.c(serializable);
    }

    @Override // E6.d
    public void c(String str, HashMap hashMap) {
        this.f2085a.a(hashMap, "sqlite_error", str);
    }

    @Override // com.dexterous.flutterlocalnotifications.h
    public void i(boolean z8) {
        this.f2085a.c(Boolean.valueOf(z8));
    }

    @Override // com.dexterous.flutterlocalnotifications.h
    public void l() {
        this.f2085a.a(null, "permissionRequestInProgress", "Another permission request is already in progress");
    }
}
