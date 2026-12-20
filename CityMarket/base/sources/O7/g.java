package O7;

import W5.C1246k;
import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1246k<String> f5529a;

    public g(C1246k<String> c1246k) {
        this.f5529a = c1246k;
    }

    @Override // O7.j
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // O7.j
    public final boolean b(com.google.firebase.installations.local.b bVar) {
        if (bVar.f() != PersistedInstallation.RegistrationStatus.UNREGISTERED && !bVar.h() && bVar.f() != PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
            return false;
        }
        this.f5529a.d(bVar.c());
        return true;
    }
}
