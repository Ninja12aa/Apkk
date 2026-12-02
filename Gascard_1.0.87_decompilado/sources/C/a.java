package C;

import B.AbstractC0025m0;
import G5.i;
import H.C0079i;
import O5.h;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import io.sentry.flutter.SafeReplayRecorderCallbacks;
import io.sentry.flutter.SentryFlutterPlugin;
import java.io.File;
import kotlin.jvm.functions.Function0;
import s0.G;
import s5.C1677e;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f670H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f671L;

    public /* synthetic */ a(int i6, Object obj) {
        this.f670H = i6;
        this.f671L = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f670H) {
            case 0:
                int i6 = b.f672a[((c) this.f671L).a().ordinal()];
                int i7 = 1;
                if (i6 != 1) {
                    if (i6 != 2) {
                        i7 = 3;
                        if (i6 != 3) {
                            if (i6 != 4) {
                                throw new C1677e();
                            }
                        } else {
                            i7 = 2;
                        }
                    }
                } else {
                    i7 = 0;
                }
                return Integer.valueOf(i7);
            case 1:
                C0079i c0079i = (C0079i) this.f671L;
                Context context = (Activity) c0079i.f1327L;
                if (context == null) {
                    context = (Context) c0079i.f1326H;
                }
                return AbstractC0025m0.l(context.getPackageName(), ".flutter.share_provider");
            case 2:
                Activity activity = (Activity) this.f671L;
                Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setPackage(null);
                }
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(67108864);
                }
                activity.startActivity(launchIntentForPackage);
                return C1686n.f12852a;
            case 3:
                return SentryFlutterPlugin.Companion.a((SafeReplayRecorderCallbacks) this.f671L);
            case 4:
                File file = (File) this.f671L;
                synchronized (G.f12616d) {
                    G.f12615c.remove(file.getAbsolutePath());
                }
                return C1686n.f12852a;
            case 5:
                Context context2 = (Context) this.f671L;
                String concat = "FlutterSharedPreferences".concat(".preferences_pb");
                i.f("fileName", concat);
                return new File(context2.getApplicationContext().getFilesDir(), "datastore/".concat(concat));
            default:
                File file2 = (File) ((a) this.f671L).invoke();
                String name = file2.getName();
                i.e("getName(...)", name);
                if (h.s(name, "").equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    i.e("getAbsoluteFile(...)", absoluteFile);
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    public /* synthetic */ a(Context context, u0.a aVar) {
        this.f670H = 5;
        this.f671L = context;
    }
}
