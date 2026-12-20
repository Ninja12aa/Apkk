package p183l7;

import androidx.annotation.NonNull;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class j extends Exception {
    @Deprecated
    public j() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NonNull String str) {
        super(str);
        C3247p.f(str, "Detail message must not be empty");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NonNull String str, @NonNull Throwable th) {
        super(str, th);
        C3247p.f(str, "Detail message must not be empty");
    }
}
