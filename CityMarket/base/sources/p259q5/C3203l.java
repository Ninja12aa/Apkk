package p259q5;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p275r5.C3247p;

/* JADX INFO: renamed from: q5.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3203l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f35133a = Collections.newSetFromMap(new WeakHashMap());

    @NonNull
    public static C3201k a(@NonNull Looper looper, @NonNull Object obj, @NonNull String str) {
        C3247p.i(obj, "Listener must not be null");
        C3247p.i(looper, "Looper must not be null");
        return new C3201k(looper, obj, str);
    }

    @NonNull
    public static <L> C3201k.a<L> b(@NonNull L l9, @NonNull String str) {
        C3247p.i(l9, "Listener must not be null");
        C3247p.f(str, "Listener type must not be empty");
        return new C3201k.a<>(l9, str);
    }
}
