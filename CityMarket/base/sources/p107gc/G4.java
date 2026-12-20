package p107gc;

/* JADX INFO: loaded from: classes3.dex */
public final class G4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final G4 f27729b = new G4("sig");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final G4 f27730c = new G4("enc");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27731a;

    public G4(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The key use identifier must not be null");
        }
        this.f27731a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof G4) {
            return this.f27731a.equals(((G4) obj).f27731a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27731a.hashCode();
    }

    public final String toString() {
        return this.f27731a;
    }
}
