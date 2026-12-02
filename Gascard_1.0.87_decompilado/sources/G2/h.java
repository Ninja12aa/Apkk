package G2;

import android.os.Looper;
import android.util.Log;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: H, reason: collision with root package name */
    public static ClassLoader f1106H;

    /* renamed from: L, reason: collision with root package name */
    public static Thread f1107L;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b0, code lost:
    
        if (r2 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader j() {
        ClassLoader classLoader;
        SecurityException e5;
        Thread thread;
        ThreadGroup threadGroup;
        synchronized (h.class) {
            if (f1106H == null) {
                Thread thread2 = f1107L;
                ClassLoader classLoader2 = null;
                if (thread2 == null) {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        thread2 = null;
                    } else {
                        synchronized (Void.class) {
                            try {
                                try {
                                    int activeGroupCount = threadGroup2.activeGroupCount();
                                    ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                                    threadGroup2.enumerate(threadGroupArr);
                                    int i6 = 0;
                                    int i7 = 0;
                                    while (true) {
                                        if (i7 < activeGroupCount) {
                                            threadGroup = threadGroupArr[i7];
                                            if ("dynamiteLoader".equals(threadGroup.getName())) {
                                                break;
                                            }
                                            i7++;
                                        } else {
                                            threadGroup = null;
                                            break;
                                        }
                                    }
                                    if (threadGroup == null) {
                                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                    }
                                    int activeCount = threadGroup.activeCount();
                                    Thread[] threadArr = new Thread[activeCount];
                                    threadGroup.enumerate(threadArr);
                                    while (true) {
                                        if (i6 < activeCount) {
                                            thread = threadArr[i6];
                                            if ("GmsDynamite".equals(thread.getName())) {
                                                break;
                                            }
                                            i6++;
                                        } else {
                                            thread = null;
                                            break;
                                        }
                                    }
                                    if (thread == null) {
                                        try {
                                            g gVar = new g(threadGroup, "GmsDynamite");
                                            try {
                                                gVar.setContextClassLoader(null);
                                                gVar.start();
                                                thread = gVar;
                                            } catch (SecurityException e6) {
                                                e5 = e6;
                                                thread = gVar;
                                                String message = e5.getMessage();
                                                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 39);
                                                sb.append("Failed to enumerate thread/threadgroup ");
                                                sb.append(message);
                                                Log.w("DynamiteLoaderV2CL", sb.toString());
                                                thread2 = thread;
                                                f1107L = thread2;
                                            }
                                        } catch (SecurityException e7) {
                                            e5 = e7;
                                        }
                                    }
                                } finally {
                                }
                            } catch (SecurityException e8) {
                                e5 = e8;
                                thread = null;
                            }
                        }
                        thread2 = thread;
                    }
                    f1107L = thread2;
                }
                synchronized (thread2) {
                    try {
                        classLoader2 = f1107L.getContextClassLoader();
                    } catch (SecurityException e9) {
                        String message2 = e9.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 41);
                        sb2.append("Failed to get thread context classloader ");
                        sb2.append(message2);
                        Log.w("DynamiteLoaderV2CL", sb2.toString());
                    }
                }
                f1106H = classLoader2;
            }
            classLoader = f1106H;
        }
        return classLoader;
    }

    public abstract View h(int i6);

    public abstract boolean i();
}
