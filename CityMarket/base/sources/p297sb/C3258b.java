package p297sb;

import com.onesignal.notifications.internal.registration.impl.FCMInstallationIdFailureReason;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lsb/b;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "Lcom/onesignal/notifications/internal/registration/impl/FCMInstallationIdFailureReason;", Constants.REASON, "", "message", "", "cause", "<init>", "(Lcom/onesignal/notifications/internal/registration/impl/FCMInstallationIdFailureReason;Ljava/lang/String;Ljava/lang/Throwable;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3258b extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final FCMInstallationIdFailureReason f35887a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3258b(@NotNull FCMInstallationIdFailureReason reason, @NotNull String message, @Nullable Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(message, "message");
        this.f35887a = reason;
    }

    public /* synthetic */ C3258b(FCMInstallationIdFailureReason fCMInstallationIdFailureReason, String str, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fCMInstallationIdFailureReason, str, (i10 & 4) != 0 ? null : th);
    }
}
