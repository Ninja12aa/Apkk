package W5;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: W5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1239d extends IllegalStateException {
    private C1239d(String str, Throwable th) {
        super(str, th);
    }

    @NonNull
    public static IllegalStateException a(@NonNull K k10) {
        String strConcat;
        if (!k10.k()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception exception = k10.getException();
        if (exception != null) {
            strConcat = "failure";
        } else if (k10.isSuccessful()) {
            strConcat = "result ".concat(String.valueOf(k10.getResult()));
        } else {
            strConcat = k10.f8914d ? "cancellation" : "unknown issue";
        }
        return new C1239d("Complete with: ".concat(strConcat), exception);
    }
}
