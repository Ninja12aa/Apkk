package p376xb;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.J;
import com.onesignal.common.threading.w;
import com.onesignal.common.threading.z;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.n;
import p316te.C3279g;

/* JADX INFO: compiled from: BroadcastCompletion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final void a(@NotNull BroadcastReceiver broadcastReceiver, @NotNull Context context, @NotNull String receiverName, @NotNull Function1 block) {
        Intrinsics.checkNotNullParameter(broadcastReceiver, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(block, "block");
        b(broadcastReceiver, context, receiverName, new b(block, null));
    }

    public static final void b(@NotNull BroadcastReceiver broadcastReceiver, @NotNull Context context, @NotNull String receiverName, @NotNull n block) {
        Intrinsics.checkNotNullParameter(broadcastReceiver, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiverName, "receiverName");
        Intrinsics.checkNotNullParameter(block, "block");
        z.f25743a.f(context);
        boolean zIsOrderedBroadcast = broadcastReceiver.isOrderedBroadcast();
        BroadcastReceiver.PendingResult pendingResultGoAsync = broadcastReceiver.goAsync();
        a aVar = new a(receiverName, pendingResultGoAsync, 8000L);
        c block2 = new c(block, zIsOrderedBroadcast, pendingResultGoAsync, null);
        d onSuccess = new d(aVar);
        AtomicBoolean atomicBoolean = F.f25640a;
        Intrinsics.checkNotNullParameter(block2, "block");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        J block3 = new J(block2, onSuccess, null);
        Intrinsics.checkNotNullParameter(block3, "block");
        C3279g.e(z.a().a(), null, null, new w(block3, null), 3);
    }
}
