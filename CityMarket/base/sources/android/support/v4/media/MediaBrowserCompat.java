package android.support.v4.media;

import E.z;
import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f10814b = Log.isLoggable("MediaBrowserCompat", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f10815a;

    public static class CustomActionResultReceiver extends p063e.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f10816c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f10817d;

        public CustomActionResultReceiver(String str, Bundle bundle, c cVar, Handler handler) {
            super(handler);
            this.f10816c = bundle;
            this.f10817d = cVar;
        }

        @Override // p063e.b
        public final void a(int i10, Bundle bundle) {
            c cVar = this.f10817d;
            if (cVar == null) {
                return;
            }
            MediaSessionCompat.a(bundle);
            if (i10 == -1) {
                cVar.getClass();
                return;
            }
            if (i10 == 0) {
                cVar.getClass();
                return;
            }
            if (i10 == 1) {
                cVar.getClass();
                return;
            }
            StringBuilder sbK = z.k(i10, "Unknown result code: ", " (extras=");
            sbK.append(this.f10816c);
            sbK.append(", resultData=");
            sbK.append(bundle);
            sbK.append(")");
            Log.w("MediaBrowserCompat", sbK.toString());
        }
    }

    public static class ItemReceiver extends p063e.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f10818c;

        public ItemReceiver(String str, d dVar, Handler handler) {
            super(handler);
            this.f10818c = dVar;
        }

        @Override // p063e.b
        public final void a(int i10, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            d dVar = this.f10818c;
            if (i10 != 0 || bundle == null || !bundle.containsKey("media_item")) {
                dVar.getClass();
                return;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                dVar.getClass();
            } else {
                dVar.getClass();
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaDescriptionCompat f10820b;

        public static class a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            public final MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final MediaItem[] newArray(int i10) {
                return new MediaItem[i10];
            }
        }

        public MediaItem(Parcel parcel) {
            this.f10819a = parcel.readInt();
            this.f10820b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.f10842a)) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f10819a = i10;
            this.f10820b = mediaDescriptionCompat;
        }

        public static void a(List list) {
            MediaItem mediaItem;
            if (list != null) {
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj : list) {
                    if (obj != null) {
                        MediaBrowser.MediaItem mediaItem2 = (MediaBrowser.MediaItem) obj;
                        mediaItem = new MediaItem(MediaDescriptionCompat.a(mediaItem2.getDescription()), mediaItem2.getFlags());
                    } else {
                        mediaItem = null;
                    }
                    arrayList.add(mediaItem);
                }
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "MediaItem{mFlags=" + this.f10819a + ", mDescription=" + this.f10820b + '}';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f10819a);
            this.f10820b.writeToParcel(parcel, i10);
        }
    }

    public static class SearchResultReceiver extends p063e.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i f10821c;

        public SearchResultReceiver(String str, Bundle bundle, i iVar, Handler handler) {
            super(handler);
            this.f10821c = iVar;
        }

        @Override // p063e.b
        public final void a(int i10, Bundle bundle) {
            MediaSessionCompat.a(bundle);
            i iVar = this.f10821c;
            if (i10 != 0 || bundle == null || !bundle.containsKey("search_results")) {
                iVar.getClass();
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            if (parcelableArray != null) {
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((MediaItem) parcelable);
                }
            }
            iVar.getClass();
        }
    }

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<h> f10822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<Messenger> f10823b;

        public a(h hVar) {
            this.f10822a = new WeakReference<>(hVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.f10823b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            WeakReference<h> weakReference2 = this.f10822a;
            if (weakReference2.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.a(data);
            h hVar = weakReference2.get();
            Messenger messenger = this.f10823b.get();
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    MediaSessionCompat.a(data.getBundle("data_root_hints"));
                    hVar.c(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"));
                } else if (i10 == 2) {
                    hVar.b(messenger);
                } else if (i10 != 3) {
                    Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                } else {
                    Bundle bundle = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle);
                    MediaSessionCompat.a(data.getBundle("data_notify_children_changed_options"));
                    String string = data.getString("data_media_item_id");
                    data.getParcelableArrayList("data_media_item_list");
                    hVar.a(messenger, string, bundle);
                }
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    hVar.b(messenger);
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f10824a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f10825b;

        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                MediaSessionCompat.Token token;
                b bVar = b.this;
                e eVar = bVar.f10825b;
                if (eVar != null) {
                    MediaBrowser mediaBrowser = eVar.f10829b;
                    try {
                        Bundle extras = mediaBrowser.getExtras();
                        if (extras != null) {
                            extras.getInt("extra_service_version", 0);
                            IBinder binder = extras.getBinder("extra_messenger");
                            if (binder != null) {
                                eVar.f10833f = new j(binder, eVar.f10830c);
                                a aVar = eVar.f10831d;
                                Messenger messenger = new Messenger(aVar);
                                eVar.f10834g = messenger;
                                aVar.getClass();
                                aVar.f10823b = new WeakReference<>(messenger);
                                try {
                                    j jVar = eVar.f10833f;
                                    Context context = eVar.f10828a;
                                    Messenger messenger2 = eVar.f10834g;
                                    jVar.getClass();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("data_package_name", context.getPackageName());
                                    bundle.putInt("data_calling_pid", Process.myPid());
                                    bundle.putBundle("data_root_hints", jVar.f10837b);
                                    jVar.a(6, bundle, messenger2);
                                } catch (RemoteException unused) {
                                    Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                                }
                            }
                            android.support.v4.media.session.b bVarL = android.support.v4.media.session.b.a.l(extras.getBinder("extra_session_binder"));
                            if (bVarL != null) {
                                MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                                if (sessionToken != null) {
                                    token = new MediaSessionCompat.Token(sessionToken, bVarL);
                                } else {
                                    Parcelable.Creator<MediaSessionCompat.Token> creator = MediaSessionCompat.Token.CREATOR;
                                    token = null;
                                }
                                eVar.f10835h = token;
                            }
                        }
                    } catch (IllegalStateException e10) {
                        Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e10);
                    }
                }
                bVar.a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                b bVar = b.this;
                e eVar = bVar.f10825b;
                bVar.b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                b bVar = b.this;
                e eVar = bVar.f10825b;
                if (eVar != null) {
                    eVar.f10833f = null;
                    eVar.f10834g = null;
                    eVar.f10835h = null;
                    a aVar = eVar.f10831d;
                    aVar.getClass();
                    aVar.f10823b = new WeakReference<>(null);
                }
                bVar.c();
            }
        }

        public void a() {
        }

        public void b() {
        }

        public void c() {
        }
    }

    public static abstract class c {
    }

    public static abstract class d {

        public class a extends MediaBrowser.ItemCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public final void onError(@NonNull String str) {
                d.this.getClass();
            }

            @Override // android.media.browse.MediaBrowser.ItemCallback
            public final void onItemLoaded(MediaBrowser.MediaItem mediaItem) {
                Parcelable.Creator<MediaItem> creator = MediaItem.CREATOR;
                if (mediaItem != null) {
                    new MediaItem(MediaDescriptionCompat.a(mediaItem.getDescription()), mediaItem.getFlags());
                }
                d.this.getClass();
            }
        }

        public d() {
            new a();
        }
    }

    public static class e implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaBrowser f10829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f10830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f10831d = new a(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p080f0.a<String, k> f10832e = new p080f0.a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public j f10833f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Messenger f10834g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public MediaSessionCompat.Token f10835h;

        public e(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            this.f10828a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f10830c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            bVar.f10825b = this;
            this.f10829b = new MediaBrowser(context, componentName, bVar.f10824a, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.h
        public final void a(Messenger messenger, String str, Bundle bundle) {
            if (this.f10834g != messenger) {
                return;
            }
            k kVar = this.f10832e.get(str);
            if (kVar == null) {
                if (MediaBrowserCompat.f10814b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            int i10 = 0;
            while (true) {
                ArrayList arrayList = kVar.f10839b;
                if (i10 < arrayList.size()) {
                    Bundle bundle2 = (Bundle) arrayList.get(i10);
                    if (bundle2 != bundle) {
                        if (bundle2 == null) {
                            if (bundle.getInt("android.media.browse.extra.PAGE", -1) != -1 || bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1) != -1) {
                                i10++;
                            }
                        } else if (bundle == null) {
                            if (bundle2.getInt("android.media.browse.extra.PAGE", -1) != -1 || bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) != -1) {
                                i10++;
                            }
                        } else if (bundle2.getInt("android.media.browse.extra.PAGE", -1) != bundle.getInt("android.media.browse.extra.PAGE", -1) || bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1) != bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1)) {
                            i10++;
                        }
                    }
                    return;
                }
                return;
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.h
        public final void b(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.h
        public final void c(Messenger messenger, String str, MediaSessionCompat.Token token) {
        }
    }

    public static class f extends e {
        public f(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    public static class g extends f {
        public g(Context context, ComponentName componentName, b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    public interface h {
        void a(Messenger messenger, String str, Bundle bundle);

        void b(Messenger messenger);

        void c(Messenger messenger, String str, MediaSessionCompat.Token token);
    }

    public static abstract class i {
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Messenger f10836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f10837b;

        public j(IBinder iBinder, Bundle bundle) {
            this.f10836a = new Messenger(iBinder);
            this.f10837b = bundle;
        }

        public final void a(int i10, Bundle bundle, Messenger messenger) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f10836a.send(messageObtain);
        }
    }

    public static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f10838a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f10839b = new ArrayList();
    }

    public static abstract class l {

        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                l.this.getClass();
                MediaItem.a(list);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str) {
                l.this.getClass();
            }
        }

        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                MediaItem.a(list);
                l.this.getClass();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                l.this.getClass();
            }
        }

        public l() {
            new Binder();
            new b();
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, b bVar, Bundle bundle) {
        this.f10815a = new g(context, componentName, bVar, bundle);
    }
}
