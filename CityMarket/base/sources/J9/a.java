package J9;

import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IPreferencesService.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a {

    /* JADX INFO: renamed from: J9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IPreferencesService.kt */
    public static final class C0046a {
    }

    @Nullable
    Boolean a(@NotNull String str, @NotNull String str2, @Nullable Boolean bool);

    @Nullable
    String b(@NotNull String str, @NotNull String str2, @Nullable String str3);

    @Nullable
    Long c(@NotNull String str, @Nullable Long l9);

    void d(@Nullable LinkedHashSet linkedHashSet, @NotNull String str);

    void e(@NotNull String str, @Nullable Long l9);

    void f(@NotNull String str, @NotNull String str2, @Nullable String str3);

    @Nullable
    Set g(@NotNull String str);

    void h(@NotNull String str, @NotNull String str2, @Nullable Boolean bool);
}
