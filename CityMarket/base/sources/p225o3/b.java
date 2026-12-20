package p225o3;

import A3.h;
import G.r;
import android.app.Application;
import android.content.Context;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.y;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.d;
import p193m3.m;

/* JADX INFO: compiled from: EmarsysFirebaseMessagingService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\rH\u0002¨\u0006\u0010"}, d2 = {"Lcom/emarsys/emarsys_sdk/api/EmarsysFirebaseMessagingService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "onMessageReceived", "", "message", "Lcom/google/firebase/messaging/RemoteMessage;", "onNewToken", "pushToken", "", "initFlutterEngine", "onCompleted", "Lkotlin/Function1;", "Lcom/emarsys/emarsys_sdk/flutter/FlutterBackgroundExecutor;", "Companion", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b extends FirebaseMessagingService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f33839a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final d f33840b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final List<y> f33841c;

    /* JADX INFO: compiled from: EmarsysFirebaseMessagingService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/emarsys_sdk/api/EmarsysFirebaseMessagingService$Companion;", "", "<init>", "()V", "configLoader", "Lcom/emarsys/config/ConfigLoader;", "messageQueue", "", "Lcom/google/firebase/messaging/RemoteMessage;", "showInitialMessages", "", "context", "Landroid/content/Context;", "handleMessageQueue", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static void a(Context context) {
            List<y> list = b.f33841c;
            synchronized (list) {
                try {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        I4.a.a(context, (y) it.next());
                    }
                    b.f33841c.clear();
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static void b(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (m.b()) {
                a(context);
                return;
            }
            d dVar = b.f33840b;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            dVar.getClass();
            c.g(d.a((Application) applicationContext).a());
            a(context);
        }
    }

    static {
        List<y> listSynchronizedList = Collections.synchronizedList(new LinkedList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        f33841c = listSynchronizedList;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onMessageReceived(@NotNull y message) {
        Intrinsics.checkNotNullParameter(message, "message");
        super.onMessageReceived(message);
        if (!m.b()) {
            r rVar = new r(16);
            Application application = getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            h hVar = new h(application);
            hVar.a(new L7.h(this, rVar, hVar));
        }
        List<y> list = f33841c;
        synchronized (list) {
            list.add(message);
        }
        f33839a.getClass();
        a.b(this);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void onNewToken(@NotNull String pushToken) {
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        super.onNewToken(pushToken);
        p225o3.a aVar = new p225o3.a(pushToken, 0);
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        h hVar = new h(application);
        hVar.a(new L7.h(this, aVar, hVar));
    }
}
