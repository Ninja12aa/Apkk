package Bb;

import com.onesignal.session.internal.influence.InfluenceChannel;
import com.onesignal.session.internal.influence.InfluenceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: compiled from: IChannelTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    void a(@Nullable String str);

    void b(@Nullable InfluenceType influenceType);

    void c(@Nullable String str);

    @NotNull
    String d();

    @Nullable
    JSONArray e();

    @NotNull
    InfluenceChannel f();

    @Nullable
    InfluenceType g();

    @Nullable
    String h();

    void i();

    void j(@Nullable JSONArray jSONArray);

    @NotNull
    JSONArray k();

    void l();

    @NotNull
    com.onesignal.session.internal.influence.a m();
}
