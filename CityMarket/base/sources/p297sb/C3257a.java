package p297sb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lsb/a;", "", "", "flagValue", "Lsb/f$b;", "registration", "", "registerApiAvailable", "<init>", "(Ljava/lang/String;Lsb/f$b;Z)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3257a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final f.b f35885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35886c;

    public C3257a(@NotNull String flagValue, @Nullable f.b bVar, boolean z10) {
        Intrinsics.checkNotNullParameter(flagValue, "flagValue");
        this.f35884a = flagValue;
        this.f35885b = bVar;
        this.f35886c = z10;
    }

    @NotNull
    public final String a() {
        StringBuilder sb2 = new StringBuilder("firebase_messaging_installation_id_enabled=");
        sb2.append(this.f35884a);
        sb2.append(", defaultFirebaseApp=");
        sb2.append(this.f35885b != null);
        sb2.append(", registerApi=");
        sb2.append(this.f35886c);
        return sb2.toString();
    }
}
