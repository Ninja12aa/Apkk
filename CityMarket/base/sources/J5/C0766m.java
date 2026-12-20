package J5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: J5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0766m implements G7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3597a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3598b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public G7.c f3599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0739i f3600d;

    public C0766m(C0739i c0739i) {
        this.f3600d = c0739i;
    }

    @Override // G7.g
    @NonNull
    public final G7.g add(String str) {
        if (this.f3597a) {
            throw new G7.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f3597a = true;
        this.f3600d.b(this.f3599c, str, this.f3598b);
        return this;
    }

    @Override // G7.g
    @NonNull
    public final G7.g add(boolean z10) {
        if (this.f3597a) {
            throw new G7.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f3597a = true;
        this.f3600d.c(this.f3599c, z10 ? 1 : 0, this.f3598b);
        return this;
    }
}
