package p343v9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ICursor.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    @NotNull
    String a(@NotNull String str);

    @Nullable
    String b(@NotNull String str);

    long c(@NotNull String str);

    float d();

    int e(@NotNull String str);

    int getCount();

    boolean moveToFirst();

    boolean moveToNext();
}
