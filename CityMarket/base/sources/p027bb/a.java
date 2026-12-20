package p027bb;

import Ya.d;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p043cb.b;
import p238p0.w;

/* JADX INFO: compiled from: INotificationDisplayBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    @Nullable
    Bitmap a();

    void b(@Nullable w wVar);

    void c(int i10, @NotNull p043cb.a aVar, @Nullable String str, @NotNull JSONObject jSONObject, @Nullable w wVar);

    @NotNull
    CharSequence d(@NotNull JSONObject jSONObject);

    @NotNull
    b.a e(@NotNull d dVar);

    @NotNull
    Intent f(int i10);

    int g();

    @NotNull
    PendingIntent h(int i10, @NotNull Intent intent);

    void i(@Nullable b.a aVar, @NotNull Notification notification);
}
