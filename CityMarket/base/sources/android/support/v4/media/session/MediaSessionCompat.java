package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteCallbackList;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.versionedparcelable.ParcelImpl;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MediaSessionCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f10873b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f10874a;

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaDescriptionCompat f10875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10876b;

        public static class a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            public final QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f10875a = mediaDescriptionCompat;
            this.f10876b = j10;
        }

        public QueueItem(Parcel parcel) {
            this.f10875a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f10876b = parcel.readLong();
        }

        public QueueItem(MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            this(null, mediaDescriptionCompat, j10);
        }

        public static void a(List list) {
            QueueItem queueItem;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj != null) {
                        MediaSession.QueueItem queueItem2 = (MediaSession.QueueItem) obj;
                        queueItem = new QueueItem(queueItem2, MediaDescriptionCompat.a(queueItem2.getDescription()), queueItem2.getQueueId());
                    } else {
                        queueItem = null;
                    }
                    arrayList.add(queueItem);
                }
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MediaSession.QueueItem {Description=");
            sb2.append(this.f10875a);
            sb2.append(", Id=");
            return android.support.v4.media.session.c.l(sb2, this.f10876b, " }");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f10875a.writeToParcel(parcel, i10);
            parcel.writeLong(this.f10876b);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ResultReceiver f10877a;

        public static class a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.f10877a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        public ResultReceiverWrapper(@NonNull ResultReceiver resultReceiver) {
            this.f10877a = resultReceiver;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            this.f10877a.writeToParcel(parcel, i10);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f10878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.support.v4.media.session.b f10879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A1.d f10880c;

        public static class a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            public final Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            public final Token[] newArray(int i10) {
                return new Token[i10];
            }
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        public Token(Object obj, android.support.v4.media.session.b bVar) {
            this(obj, bVar, null);
        }

        public Token(Object obj, android.support.v4.media.session.b bVar, A1.d dVar) {
            this.f10878a = obj;
            this.f10879b = bVar;
            this.f10880c = dVar;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f10878a;
            if (obj2 == null) {
                return token.f10878a == null;
            }
            Object obj3 = token.f10878a;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public final int hashCode() {
            Object obj = this.f10878a;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.f10878a, i10);
        }
    }

    public class a extends c {
        public a(MediaSessionCompat mediaSessionCompat) {
        }
    }

    public class b extends c {
        public b(MediaSessionCompat mediaSessionCompat) {
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<d> f10882b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f10884d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f10883c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f10881a = new b();

        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what == 1) {
                    c cVar = c.this;
                    d dVar = cVar.f10882b.get();
                    if (dVar == null) {
                        return;
                    }
                    dVar.d((androidx.media.a) message.obj);
                    cVar.a();
                    dVar.d(null);
                }
            }
        }

        public class b extends MediaSession.Callback {
            public b() {
            }

            public final void a() {
                WeakReference<d> weakReference = c.this.f10882b;
                d dVar = weakReference != null ? weakReference.get() : null;
                if (dVar != null) {
                    dVar.d(null);
                }
            }

            public final void b() {
                if (Build.VERSION.SDK_INT >= 28) {
                    return;
                }
                WeakReference<d> weakReference = c.this.f10882b;
                d dVar = weakReference != null ? weakReference.get() : null;
                if (dVar == null) {
                    return;
                }
                String strB = dVar.b();
                if (TextUtils.isEmpty(strB)) {
                    strB = "android.media.session.MediaController";
                }
                dVar.d(new androidx.media.a(strB, -1, -1));
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
                MediaSessionCompat.a(bundle);
                b();
                try {
                    boolean zEquals = str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER");
                    c cVar = c.this;
                    if (zEquals) {
                        e eVar = (e) cVar.f10882b.get();
                        if (eVar != null) {
                            Bundle bundle2 = new Bundle();
                            Token token = eVar.f10888b;
                            android.support.v4.media.session.b bVar = token.f10879b;
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", bVar == null ? null : bVar.asBinder());
                            A1.d dVar = token.f10880c;
                            if (dVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(dVar));
                                bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                            }
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        cVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        cVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        cVar.getClass();
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                    } else {
                        cVar.getClass();
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                MediaSessionCompat.a(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                boolean zEquals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                c cVar = c.this;
                if (zEquals) {
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                    bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                    bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                    bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                    bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                    bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                    cVar.getClass();
                } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                    bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                    cVar.getClass();
                } else {
                    cVar.getClass();
                }
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(Intent intent) {
                KeyEvent keyEvent;
                b();
                c cVar = c.this;
                boolean z10 = false;
                if (Build.VERSION.SDK_INT >= 27) {
                    cVar.getClass();
                } else {
                    d dVar = cVar.f10882b.get();
                    if (dVar != null && cVar.f10883c != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                        androidx.media.a aVarE = dVar.e();
                        int keyCode = keyEvent.getKeyCode();
                        if (keyCode == 79 || keyCode == 85) {
                            if (keyEvent.getRepeatCount() > 0) {
                                cVar.a();
                            } else if (cVar.f10884d) {
                                cVar.f10883c.removeMessages(1);
                                cVar.f10884d = false;
                                dVar.r();
                            } else {
                                cVar.f10884d = true;
                                a aVar = cVar.f10883c;
                                aVar.sendMessageDelayed(aVar.obtainMessage(1, aVarE), ViewConfiguration.getDoubleTapTimeout());
                            }
                            z10 = true;
                        } else {
                            cVar.a();
                        }
                    }
                }
                a();
                return z10 || super.onMediaButtonEvent(intent);
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(Uri uri, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(String str, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(Uri uri, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long j10) {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(Rating rating) {
                b();
                RatingCompat.a(rating);
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long j10) {
                b();
                c.this.getClass();
                a();
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                b();
                c.this.getClass();
                a();
            }
        }

        public final void a() {
            if (this.f10884d) {
                this.f10884d = false;
                this.f10883c.removeMessages(1);
                d dVar = this.f10882b.get();
                if (dVar == null) {
                    return;
                }
                dVar.r();
            }
        }
    }

    public interface d {
        Token a();

        String b();

        void c(c cVar, Handler handler);

        void d(androidx.media.a aVar);

        androidx.media.a e();

        void r();
    }

    public static class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaSession f10887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Token f10888b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f10890d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.media.a f10892f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f10889c = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final RemoteCallbackList<android.support.v4.media.session.a> f10891e = new RemoteCallbackList<>();

        public class a extends android.support.v4.media.session.b.a {
            public a() {
            }

            @Override // android.support.v4.media.session.b
            public final void B3(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void F2() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void H0(int i10, int i11) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void H2(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void H3(Bundle bundle, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void I2() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void J(android.support.v4.media.session.a aVar) {
                e eVar = e.this;
                eVar.getClass();
                eVar.f10891e.register(aVar, new androidx.media.a("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
            }

            @Override // android.support.v4.media.session.b
            public final void N2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void O2(Bundle bundle, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void P1(float f10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final CharSequence Q0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final boolean Q1(KeyEvent keyEvent) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void R(RatingCompat ratingCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void S(Bundle bundle, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void T2(String str, Bundle bundle, ResultReceiverWrapper resultReceiverWrapper) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void U(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void U0(Bundle bundle, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void U2() {
            }

            @Override // android.support.v4.media.session.b
            public final Bundle W0() {
                e eVar = e.this;
                if (eVar.f10890d == null) {
                    return null;
                }
                return new Bundle(eVar.f10890d);
            }

            @Override // android.support.v4.media.session.b
            public final void X0(android.support.v4.media.session.a aVar) {
                e.this.f10891e.unregister(aVar);
            }

            @Override // android.support.v4.media.session.b
            public final void X2(int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void Y(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void a3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final boolean b0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void b2(RatingCompat ratingCompat, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void d0(MediaDescriptionCompat mediaDescriptionCompat) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void e3(Bundle bundle, String str) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final PendingIntent f0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void f2(MediaDescriptionCompat mediaDescriptionCompat, int i10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final String g2() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final Bundle getExtras() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final MediaMetadataCompat getMetadata() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final String getPackageName() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void j2(boolean z10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void k0() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void k1(int i10, int i11) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void l1() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void m3() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final void next() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void o3(long j10) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void pause() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void previous() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void q1(Uri uri, Bundle bundle) {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void r() {
                e.this.getClass();
            }

            @Override // android.support.v4.media.session.b
            public final ParcelableVolumeInfo r3() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void stop() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final long v() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void w0() {
                throw new AssertionError();
            }

            @Override // android.support.v4.media.session.b
            public final void w1(long j10) {
                throw new AssertionError();
            }
        }

        public e(Context context, String str, A1.d dVar, Bundle bundle) {
            MediaSession mediaSession = new MediaSession(context, str);
            this.f10887a = mediaSession;
            this.f10888b = new Token(mediaSession.getSessionToken(), new a(), dVar);
            this.f10890d = bundle;
            mediaSession.setFlags(3);
        }

        public e(Object obj) {
            if (!(obj instanceof MediaSession)) {
                throw new IllegalArgumentException("mediaSession is not a valid MediaSession object");
            }
            MediaSession mediaSession = (MediaSession) obj;
            this.f10887a = mediaSession;
            this.f10888b = new Token(mediaSession.getSessionToken(), new a());
            this.f10890d = null;
            mediaSession.setFlags(3);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d
        public final Token a() {
            return this.f10888b;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d
        public final String b() {
            MediaSession mediaSession = this.f10887a;
            try {
                return (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e10) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e10);
                return null;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d
        public final void c(c cVar, Handler handler) {
            this.f10887a.setCallback(cVar == null ? null : cVar.f10881a, handler);
            if (cVar != null) {
                cVar.f10882b = new WeakReference<>(this);
                c.a aVar = cVar.f10883c;
                if (aVar != null) {
                    aVar.removeCallbacksAndMessages(null);
                }
                cVar.f10883c = cVar.new a(handler.getLooper());
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d
        public void d(androidx.media.a aVar) {
            synchronized (this.f10889c) {
                this.f10892f = aVar;
            }
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d
        public androidx.media.a e() {
            androidx.media.a aVar;
            synchronized (this.f10889c) {
                aVar = this.f10892f;
            }
            return aVar;
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.d
        public final void r() {
        }
    }

    public static class f extends e {
        public f(Context context, String str, A1.d dVar, Bundle bundle) {
            super(context, str, dVar, bundle);
        }

        public f(Object obj) {
            super(obj);
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.e, android.support.v4.media.session.MediaSessionCompat.d
        public final void d(androidx.media.a aVar) {
        }

        @Override // android.support.v4.media.session.MediaSessionCompat.e, android.support.v4.media.session.MediaSessionCompat.d
        @NonNull
        public final androidx.media.a e() {
            return new androidx.media.a(this.f10887a.getCurrentControllerInfo());
        }
    }

    private MediaSessionCompat(Context context, d dVar) {
        new ArrayList();
        this.f10874a = dVar;
        new MediaControllerCompat(context, this);
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str) {
        this(context, str, null, null);
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str, ComponentName componentName, PendingIntent pendingIntent) {
        this(context, str, componentName, pendingIntent, null);
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle) {
        this(context, str, componentName, pendingIntent, bundle, null);
    }

    public MediaSessionCompat(@NonNull Context context, @NonNull String str, ComponentName componentName, PendingIntent pendingIntent, Bundle bundle, A1.d dVar) {
        new ArrayList();
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("tag must not be null or empty");
        }
        if (componentName == null) {
            int i10 = p144j1.a.f30519a;
            Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 1) {
                ActivityInfo activityInfo = listQueryBroadcastReceivers.get(0).activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
            } else {
                if (listQueryBroadcastReceivers.size() > 1) {
                    Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                }
                componentName = null;
            }
            if (componentName == null) {
                Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
            }
        }
        if (componentName != null && pendingIntent == null) {
            Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
            intent2.setComponent(componentName);
            pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, 0);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            f fVar = new f(context, str, dVar, bundle);
            this.f10874a = fVar;
            fVar.c(new a(this), new Handler());
            fVar.f10887a.setMediaButtonReceiver(pendingIntent);
        } else {
            e eVar = new e(context, str, dVar, bundle);
            this.f10874a = eVar;
            eVar.c(new b(this), new Handler());
            eVar.f10887a.setMediaButtonReceiver(pendingIntent);
        }
        new MediaControllerCompat(context, this);
        if (f10873b == 0) {
            f10873b = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
        }
    }

    public static void a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }
}
