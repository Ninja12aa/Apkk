package p027bb;

import Ya.d;
import android.app.Notification;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p043cb.a;
import p238p0.w;
import p361wb.b;

/* JADX INFO: compiled from: ISummaryNotificationDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    void a(int i10, @NotNull a aVar, @NotNull String str, @NotNull JSONObject jSONObject, @Nullable w wVar);

    @Nullable
    Object b(@NotNull d dVar, @NotNull b bVar);

    @NotNull
    Notification c(@NotNull d dVar, @Nullable w wVar);

    @Nullable
    Object d(@NotNull d dVar, @Nullable cb.b.a aVar, int i10, @NotNull p077ed.c cVar);

    @Nullable
    Object e(@NotNull d dVar, @NotNull a aVar, int i10, int i11, @NotNull p077ed.c cVar);
}
