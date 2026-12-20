package Q5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: Q5.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1022j extends C1030s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f6244c;

    public C1022j(float f10) {
        super(0, Float.valueOf(Math.max(f10, 0.0f)));
        this.f6244c = Math.max(f10, 0.0f);
    }

    @Override // Q5.C1030s
    @NonNull
    public final String toString() {
        return "[Dash: length=" + this.f6244c + "]";
    }
}
