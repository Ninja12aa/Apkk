package p293s7;

import androidx.annotation.NonNull;
import p372x7.e;

/* JADX INFO: compiled from: CrashlyticsNativeComponent.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    @NonNull
    g getSessionFileProvider(@NonNull String str);

    boolean hasCrashDataForCurrentSession();

    boolean hasCrashDataForSession(@NonNull String str);

    void prepareNativeSession(@NonNull String str, @NonNull String str2, long j10, @NonNull e eVar);
}
