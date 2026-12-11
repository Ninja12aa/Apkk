package H1;

import com.google.firebase.perf.FirebasePerformance;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class J {

    /* renamed from: S, reason: collision with root package name */
    public static final J f1858S;

    /* renamed from: T, reason: collision with root package name */
    public static final J f1859T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ J[] f1860U;

    static {
        J j = new J(FirebasePerformance.HttpMethod.GET, 0);
        f1858S = j;
        J j6 = new J(FirebasePerformance.HttpMethod.POST, 1);
        f1859T = j6;
        f1860U = new J[]{j, j6, new J(FirebasePerformance.HttpMethod.DELETE, 2)};
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f1860U.clone();
    }
}
