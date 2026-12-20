package Q5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: Q5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1024l extends C1030s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6245c;

    public C1024l(float f10) {
        super(2, Float.valueOf(Math.max(f10, 0.0f)));
        this.f6245c = Math.max(f10, 0.0f);
    }

    @Override // Q5.C1030s
    @NonNull
    public final String toString() {
        return "[Gap: length=" + this.f6245c + "]";
    }
}
