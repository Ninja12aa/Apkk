package p277r7;

import android.annotation.SuppressLint;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.common.A;
import com.google.firebase.crashlytics.internal.common.B;
import com.google.firebase.crashlytics.internal.common.RunnableC2455x;
import com.google.firebase.crashlytics.internal.common.S;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.flutter.plugins.firebase.crashlytics.FlutterError;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p293s7.f;

/* JADX INFO: compiled from: FlutterFirebaseCrashlyticsInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/google/firebase/crashlytics/FlutterFirebaseCrashlyticsInternal;", "", "<init>", "()V", "Companion", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f35669a = new a(null);

    /* JADX INFO: compiled from: FlutterFirebaseCrashlyticsInternal.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0005H\u0007J\u0016\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/crashlytics/FlutterFirebaseCrashlyticsInternal$Companion;", "", "<init>", "()V", "LOADING_UNIT_KEY", "", "FLUTTER_BUILD_ID_DEFAULT_KEY", "recordFatalException", "", "throwable", "", "setFlutterBuildId", Constants.BUILD_ID, "setLoadingUnits", Constants.LOADING_UNITS, "", "firebase_crashlytics_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @SuppressLint({"VisibleForTests"})
        public static void a(@Nullable FlutterError flutterError) {
            B b10 = FirebaseCrashlytics.getInstance().f21472a;
            b10.getClass();
            f fVar = f.f35828b;
            StringBuilder sb2 = new StringBuilder("Recorded on-demand fatal events: ");
            S s10 = b10.f21478c;
            sb2.append(s10.f21538a.get());
            fVar.b(sb2.toString(), null);
            fVar.b("Dropped on-demand fatal events: " + s10.f21539b.get(), null);
            b10.f21491p.f36690a.a(new A(0, b10, flutterError));
        }

        @SuppressLint({"VisibleForTests"})
        public static void b(@NotNull List loadingUnits) {
            Intrinsics.checkNotNullParameter(loadingUnits, "loadingUnits");
            int i10 = 0;
            for (Object obj : loadingUnits) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p.l();
                    throw null;
                }
                B b10 = FirebaseCrashlytics.getInstance().f21472a;
                b10.f21491p.f36690a.a(new RunnableC2455x(b10, Dc.a.k(i11, "com.crashlytics.flutter.build-id."), (String) obj, 1));
                i10 = i11;
            }
        }
    }

    private e() {
    }
}
