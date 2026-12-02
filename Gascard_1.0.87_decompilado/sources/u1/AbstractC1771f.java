package u1;

import M1.T;
import android.content.Context;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectOutputStream;
import o5.C1510G;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1771f {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0096 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #5 {, blocks: (B:4:0x0003, B:10:0x0029, B:12:0x002c, B:16:0x0096, B:23:0x003a, B:44:0x006a, B:46:0x006d, B:47:0x007f, B:50:0x0078, B:36:0x0057, B:38:0x005a, B:33:0x0091, B:26:0x0080, B:28:0x0083), top: B:3:0x0003, inners: #6, #8 }] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Throwable, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized C1787v a() {
        C1787v c1787v;
        C1510G c1510g;
        Throwable th;
        C1510G c1510g2;
        String str;
        C1510G c1510g3;
        Context context;
        synchronized (AbstractC1771f.class) {
            Context a6 = t1.s.a();
            c1787v = null;
            try {
                try {
                    FileInputStream openFileInput = a6.openFileInput("AppEventsLogger.persistedevents");
                    G5.i.e("context.openFileInput(PERSISTED_EVENTS_FILENAME)", openFileInput);
                    c1510g2 = new C1510G(new BufferedInputStream(openFileInput), 1);
                    try {
                        Object readObject = c1510g2.readObject();
                        G5.i.d("null cannot be cast to non-null type com.facebook.appevents.PersistedEvents", readObject);
                        C1787v c1787v2 = (C1787v) readObject;
                        T.d(c1510g2);
                        try {
                            File fileStreamPath = a6.getFileStreamPath("AppEventsLogger.persistedevents");
                            fileStreamPath.delete();
                            context = fileStreamPath;
                            c1510g3 = c1510g2;
                        } catch (Exception e5) {
                            Log.w("u1.f", "Got unexpected exception when removing events file: ", e5);
                            context = e5;
                            c1510g3 = "Got unexpected exception when removing events file: ";
                        }
                        c1787v = c1787v2;
                        a6 = context;
                        c1510g = c1510g3;
                    } catch (FileNotFoundException unused) {
                        T.d(c1510g2);
                        try {
                            a6.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                        } catch (Exception e6) {
                            e = e6;
                            str = "u1.f";
                            Log.w(str, "Got unexpected exception when removing events file: ", e);
                            if (c1787v == null) {
                            }
                            return c1787v;
                        }
                        if (c1787v == null) {
                        }
                        return c1787v;
                    } catch (Exception e7) {
                        e = e7;
                        Log.w("u1.f", "Got unexpected exception while reading events: ", e);
                        T.d(c1510g2);
                        try {
                            File fileStreamPath2 = a6.getFileStreamPath("AppEventsLogger.persistedevents");
                            fileStreamPath2.delete();
                            a6 = fileStreamPath2;
                            c1510g = c1510g2;
                        } catch (Exception e8) {
                            e = e8;
                            str = "u1.f";
                            Log.w(str, "Got unexpected exception when removing events file: ", e);
                            if (c1787v == null) {
                            }
                            return c1787v;
                        }
                        if (c1787v == null) {
                        }
                        return c1787v;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    T.d(c1510g);
                    try {
                        a6.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e9) {
                        Log.w("u1.f", "Got unexpected exception when removing events file: ", e9);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused2) {
                c1510g2 = null;
            } catch (Exception e10) {
                e = e10;
                c1510g2 = null;
            } catch (Throwable th3) {
                c1510g = null;
                th = th3;
                T.d(c1510g);
                a6.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                throw th;
            }
            if (c1787v == null) {
                c1787v = new C1787v();
            }
        }
        return c1787v;
    }

    public static final void b(C1787v c1787v) {
        ObjectOutputStream objectOutputStream;
        Context a6 = t1.s.a();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(a6.openFileOutput("AppEventsLogger.persistedevents", 0)));
        } catch (Throwable th) {
            th = th;
        }
        try {
            objectOutputStream.writeObject(c1787v);
            T.d(objectOutputStream);
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            try {
                Log.w("u1.f", "Got unexpected exception while persisting events: ", th);
                try {
                    a6.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception unused) {
                }
            } finally {
                T.d(objectOutputStream2);
            }
        }
    }
}
