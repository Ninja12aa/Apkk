package com.facebook.appevents;

import H1.w;
import android.content.Context;
import android.util.Log;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class AppEventDiskStore {
    private static final String PERSISTED_EVENTS_FILENAME = "AppEventsLogger.persistedevents";
    public static final AppEventDiskStore INSTANCE = new AppEventDiskStore();
    private static final String TAG = AppEventDiskStore.class.getName();

    public static final class MovedClassObjectInputStream extends ObjectInputStream {
        private static final String ACCESS_TOKEN_APP_ID_PAIR_SERIALIZATION_PROXY_V1_CLASS_NAME = "com.facebook.appevents.AppEventsLogger$AccessTokenAppIdPair$SerializationProxyV1";
        private static final String APP_EVENT_SERIALIZATION_PROXY_V1_CLASS_NAME = "com.facebook.appevents.AppEventsLogger$AppEvent$SerializationProxyV2";
        public static final Companion Companion = new Companion(null);

        public static final class Companion {
            public /* synthetic */ Companion(f fVar) {
                this();
            }

            private Companion() {
            }
        }

        public MovedClassObjectInputStream(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        public ObjectStreamClass readClassDescriptor() {
            ObjectStreamClass resultClassDescriptor = super.readClassDescriptor();
            if (l.a(resultClassDescriptor.getName(), ACCESS_TOKEN_APP_ID_PAIR_SERIALIZATION_PROXY_V1_CLASS_NAME)) {
                resultClassDescriptor = ObjectStreamClass.lookup(AccessTokenAppIdPair.SerializationProxyV1.class);
            } else if (l.a(resultClassDescriptor.getName(), APP_EVENT_SERIALIZATION_PROXY_V1_CLASS_NAME)) {
                resultClassDescriptor = ObjectStreamClass.lookup(AppEvent.SerializationProxyV2.class);
            }
            l.e(resultClassDescriptor, "resultClassDescriptor");
            return resultClassDescriptor;
        }
    }

    private AppEventDiskStore() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00b5 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #13 {, blocks: (B:4:0x0003, B:14:0x002e, B:16:0x00b5, B:22:0x003d, B:23:0x0041, B:42:0x0066, B:45:0x0071, B:35:0x007d, B:38:0x0088, B:56:0x008d, B:57:0x009f, B:60:0x0098, B:27:0x00a0, B:31:0x00ab, B:7:0x000b, B:12:0x002b, B:40:0x005f, B:33:0x0076, B:51:0x004f, B:52:0x0052), top: B:3:0x0003, inners: #0, #4, #5, #9, #10, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized com.facebook.appevents.PersistedEvents readAndClearStore() {
        /*
            java.lang.Class<com.facebook.appevents.AppEventDiskStore> r0 = com.facebook.appevents.AppEventDiskStore.class
            monitor-enter(r0)
            com.facebook.appevents.internal.AppEventUtility.assertIsNotMainThread()     // Catch: java.lang.Throwable -> L39
            android.content.Context r1 = H1.w.a()     // Catch: java.lang.Throwable -> L39
            r2 = 0
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.FileInputStream r3 = r1.openFileInput(r3)     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            java.lang.String r4 = "context.openFileInput(PERSISTED_EVENTS_FILENAME)"
            kotlin.jvm.internal.l.e(r3, r4)     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            com.facebook.appevents.AppEventDiskStore$MovedClassObjectInputStream r4 = new com.facebook.appevents.AppEventDiskStore$MovedClassObjectInputStream     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            java.io.BufferedInputStream r5 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            java.lang.Object r3 = r4.readObject()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r5 = "null cannot be cast to non-null type com.facebook.appevents.PersistedEvents"
            kotlin.jvm.internal.l.d(r3, r5)     // Catch: java.lang.Throwable -> L4c
            com.facebook.appevents.PersistedEvents r3 = (com.facebook.appevents.PersistedEvents) r3     // Catch: java.lang.Throwable -> L4c
            r4.close()     // Catch: java.lang.ClassNotFoundException -> L46 java.io.IOException -> L48 java.io.FileNotFoundException -> L4a java.lang.Throwable -> L53
            java.lang.String r2 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            r1.delete()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L3c
            goto Lb3
        L39:
            r1 = move-exception
            goto Lbc
        L3c:
            r1 = move-exception
            java.lang.String r2 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "Got unexpected exception when removing events file: "
        L41:
            android.util.Log.w(r2, r4, r1)     // Catch: java.lang.Throwable -> L39
            goto Lb3
        L46:
            r2 = move-exception
            goto L5f
        L48:
            r2 = move-exception
            goto L76
        L4a:
            r2 = r3
            goto La0
        L4c:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L4e
        L4e:
            r5 = move-exception
            X2.O2.a(r4, r3)     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
            throw r5     // Catch: java.lang.Throwable -> L53 java.lang.ClassNotFoundException -> L55 java.io.IOException -> L5a java.io.FileNotFoundException -> La0
        L53:
            r2 = move-exception
            goto L8d
        L55:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
            goto L5f
        L5a:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
            goto L76
        L5f:
            java.lang.String r4 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "Got unexpected exception while reading events: "
            android.util.Log.w(r4, r5, r2)     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L70
            r1.delete()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L70
            goto Lb3
        L70:
            r1 = move-exception
            java.lang.String r2 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            goto L41
        L76:
            java.lang.String r4 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L53
            java.lang.String r5 = "Got unexpected exception while reading events: "
            android.util.Log.w(r4, r5, r2)     // Catch: java.lang.Throwable -> L53
            java.lang.String r2 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r2)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L87
            r1.delete()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L87
            goto Lb3
        L87:
            r1 = move-exception
            java.lang.String r2 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            goto L41
        L8d:
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L97
            r1.delete()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> L97
            goto L9f
        L97:
            r1 = move-exception
            java.lang.String r3 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L39
        L9f:
            throw r2     // Catch: java.lang.Throwable -> L39
        La0:
            java.lang.String r3 = "AppEventsLogger.persistedevents"
            java.io.File r1 = r1.getFileStreamPath(r3)     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> Laa
            r1.delete()     // Catch: java.lang.Throwable -> L39 java.lang.Exception -> Laa
            goto Lb2
        Laa:
            r1 = move-exception
            java.lang.String r3 = com.facebook.appevents.AppEventDiskStore.TAG     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "Got unexpected exception when removing events file: "
            android.util.Log.w(r3, r4, r1)     // Catch: java.lang.Throwable -> L39
        Lb2:
            r3 = r2
        Lb3:
            if (r3 != 0) goto Lba
            com.facebook.appevents.PersistedEvents r3 = new com.facebook.appevents.PersistedEvents     // Catch: java.lang.Throwable -> L39
            r3.<init>()     // Catch: java.lang.Throwable -> L39
        Lba:
            monitor-exit(r0)
            return r3
        Lbc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L39
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.AppEventDiskStore.readAndClearStore():com.facebook.appevents.PersistedEvents");
    }

    public static final void saveEventsToDisk$facebook_core_release(PersistedEvents persistedEvents) {
        Context a3 = w.a();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(a3.openFileOutput(PERSISTED_EVENTS_FILENAME, 0)));
            try {
                objectOutputStream.writeObject(persistedEvents);
                objectOutputStream.close();
            } finally {
            }
        } catch (IOException e6) {
            Log.w(TAG, "Got unexpected exception while persisting events: ", e6);
            try {
                a3.getFileStreamPath(PERSISTED_EVENTS_FILENAME).delete();
            } catch (Exception unused) {
            }
        }
    }
}
