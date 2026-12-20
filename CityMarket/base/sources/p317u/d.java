package p317u;

import java.util.Arrays;

/* JADX INFO: compiled from: BiometricErrorData.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f36385b;

    public d(int i10, CharSequence charSequence) {
        this.f36384a = i10;
        this.f36385b = charSequence;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f36384a != dVar.f36384a) {
            return false;
        }
        CharSequence charSequence = this.f36385b;
        String string = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = dVar.f36385b;
        String string2 = charSequence2 != null ? charSequence2.toString() : null;
        return (string == null && string2 == null) || (string != null && string.equals(string2));
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f36384a);
        CharSequence charSequence = this.f36385b;
        return Arrays.hashCode(new Object[]{numValueOf, charSequence != null ? charSequence.toString() : null});
    }
}
