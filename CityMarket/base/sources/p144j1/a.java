package p144j1;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import android.view.KeyEvent;
import androidx.datastore.preferences.protobuf.C1443e;
import java.util.List;

/* JADX INFO: compiled from: MediaButtonReceiver.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f30519a = 0;

    /* JADX INFO: renamed from: j1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaButtonReceiver.java */
    public static class C0370a extends MediaBrowserCompat.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f30520c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Intent f30521d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final BroadcastReceiver.PendingResult f30522e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public MediaBrowserCompat f30523f;

        public C0370a(Context context, Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            this.f30520c = context;
            this.f30521d = intent;
            this.f30522e = pendingResult;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b
        public final void a() {
            try {
                Context context = this.f30520c;
                MediaBrowserCompat.g gVar = this.f30523f.f10815a;
                if (gVar.f10835h == null) {
                    MediaSession.Token sessionToken = gVar.f10829b.getSessionToken();
                    MediaSessionCompat.Token token = null;
                    if (sessionToken != null) {
                        token = new MediaSessionCompat.Token(sessionToken, null);
                    } else {
                        Parcelable.Creator<MediaSessionCompat.Token> creator = MediaSessionCompat.Token.CREATOR;
                    }
                    gVar.f10835h = token;
                }
                MediaControllerCompat mediaControllerCompat = new MediaControllerCompat(context, gVar.f10835h);
                KeyEvent keyEvent = (KeyEvent) this.f30521d.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    throw new IllegalArgumentException("KeyEvent may not be null");
                }
                mediaControllerCompat.f10863a.f10864a.dispatchMediaButtonEvent(keyEvent);
                d();
            } catch (RemoteException e10) {
                Log.e("MediaButtonReceiver", "Failed to create a media controller", e10);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b
        public final void b() {
            d();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.b
        public final void c() {
            d();
        }

        public final void d() {
            Messenger messenger;
            MediaBrowserCompat.g gVar = this.f30523f.f10815a;
            MediaBrowserCompat.j jVar = gVar.f10833f;
            if (jVar != null && (messenger = gVar.f10834g) != null) {
                try {
                    jVar.a(7, null, messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            gVar.f10829b.disconnect();
            this.f30522e.finish();
        }
    }

    public static ComponentName a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
        if (listQueryIntentServices.size() == 1) {
            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
            return new ComponentName(serviceInfo.packageName, serviceInfo.name);
        }
        if (listQueryIntentServices.isEmpty()) {
            return null;
        }
        StringBuilder sbQ = C1443e.q("Expected 1 service that handles ", str, ", found ");
        sbQ.append(listQueryIntentServices.size());
        throw new IllegalStateException(sbQ.toString());
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null || !"android.intent.action.MEDIA_BUTTON".equals(intent.getAction()) || !intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Log.d("MediaButtonReceiver", "Ignore unsupported intent: " + intent);
            return;
        }
        ComponentName componentNameA = a(context, "android.intent.action.MEDIA_BUTTON");
        if (componentNameA != null) {
            intent.setComponent(componentNameA);
            context.startForegroundService(intent);
            return;
        }
        ComponentName componentNameA2 = a(context, "android.media.browse.MediaBrowserService");
        if (componentNameA2 == null) {
            throw new IllegalStateException("Could not find any Service that handles android.intent.action.MEDIA_BUTTON or implements a media browser service.");
        }
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        Context applicationContext = context.getApplicationContext();
        C0370a c0370a = new C0370a(applicationContext, intent, pendingResultGoAsync);
        MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat(applicationContext, componentNameA2, c0370a, null);
        c0370a.f30523f = mediaBrowserCompat;
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        mediaBrowserCompat.f10815a.f10829b.connect();
    }
}
