package p243p5;

import androidx.annotation.NonNull;
import p227o5.C3127d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class r extends UnsupportedOperationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3127d f34451a;

    public r(@NonNull C3127d c3127d) {
        this.f34451a = c3127d;
    }

    @Override // java.lang.Throwable
    @NonNull
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f34451a));
    }
}
