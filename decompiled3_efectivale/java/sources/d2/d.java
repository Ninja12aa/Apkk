package d2;

import android.os.Looper;
import android.util.Log;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static ClassLoader f11587a;

    /* renamed from: b, reason: collision with root package name */
    private static Thread f11588b;

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a3, code lost:
    
        if (r1 == null) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader a() {
        ClassLoader classLoader;
        SecurityException e6;
        Thread thread;
        ThreadGroup threadGroup;
        synchronized (d.class) {
            if (f11587a == null) {
                Thread thread2 = f11588b;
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
                                            c cVar = new c(threadGroup, "GmsDynamite");
                                            try {
                                                cVar.setContextClassLoader(null);
                                                cVar.start();
                                                thread = cVar;
                                            } catch (SecurityException e7) {
                                                e6 = e7;
                                                thread = cVar;
                                                Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e6.getMessage());
                                                thread2 = thread;
                                                f11588b = thread2;
                                            }
                                        } catch (SecurityException e8) {
                                            e6 = e8;
                                        }
                                    }
                                } catch (SecurityException e9) {
                                    e6 = e9;
                                    thread = null;
                                }
                            } finally {
                            }
                        }
                        thread2 = thread;
                    }
                    f11588b = thread2;
                }
                synchronized (thread2) {
                    try {
                        classLoader2 = f11588b.getContextClassLoader();
                    } catch (SecurityException e10) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e10.getMessage());
                    }
                }
                f11587a = classLoader2;
            }
            classLoader = f11587a;
        }
        return classLoader;
    }
}
