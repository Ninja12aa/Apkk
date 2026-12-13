package r7;

import R2.C;
import android.util.Log;
import android.util.LongSparseArray;
import java.util.List;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import x7.C1499h;

/* renamed from: r7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1215b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1215b f15755a = new C1215b();

    /* renamed from: b, reason: collision with root package name */
    public static final C1499h f15756b = AbstractC1032b.D(new L6.a(4));

    public static Z6.n a() {
        return (Z6.n) f15756b.getValue();
    }

    public static void b(Z6.f binaryMessenger, final C1213B c1213b) {
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        Object obj = null;
        J5.B b9 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.initialize", StringUtils.EMPTY), (Object) a(), obj, 16);
        if (c1213b != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: r7.a
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    LongSparseArray longSparseArray;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i9) {
                        case 0:
                            C1213B c1213b2 = c1213b;
                            int i10 = 0;
                            while (true) {
                                try {
                                    longSparseArray = c1213b2.f15749a;
                                } catch (Throwable th) {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                                if (i10 >= longSparseArray.size()) {
                                    longSparseArray.clear();
                                    K8 = AbstractC1198l.m(null);
                                    c3.h(K8);
                                    break;
                                } else {
                                    ((w) longSparseArray.valueAt(i10)).b();
                                    i10++;
                                }
                            }
                        case 1:
                            C1213B c1213b3 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K9 = AbstractC1198l.m(Long.valueOf(c1213b3.a((C1219f) obj3)));
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1213B c1213b4 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K10 = AbstractC1198l.m(c1213b4.b((C1219f) obj4));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1213B c1213b5 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c1213b5.c(((Long) obj5).longValue());
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1213B c1213b6 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                c1213b6.f15751c.f620b = ((Boolean) obj6).booleanValue();
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        default:
                            C1213B c1213b7 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            try {
                                K13 = AbstractC1198l.m(c1213b7.d((String) obj7, (String) list.get(1)));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForPlatformView", StringUtils.EMPTY), (Object) a(), obj, 16);
        if (c1213b != null) {
            final int i10 = 1;
            b10.F(new Z6.b() { // from class: r7.a
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    LongSparseArray longSparseArray;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i10) {
                        case 0:
                            C1213B c1213b2 = c1213b;
                            int i102 = 0;
                            while (true) {
                                try {
                                    longSparseArray = c1213b2.f15749a;
                                } catch (Throwable th) {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                                if (i102 >= longSparseArray.size()) {
                                    longSparseArray.clear();
                                    K8 = AbstractC1198l.m(null);
                                    c3.h(K8);
                                    break;
                                } else {
                                    ((w) longSparseArray.valueAt(i102)).b();
                                    i102++;
                                }
                            }
                        case 1:
                            C1213B c1213b3 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K9 = AbstractC1198l.m(Long.valueOf(c1213b3.a((C1219f) obj3)));
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1213B c1213b4 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K10 = AbstractC1198l.m(c1213b4.b((C1219f) obj4));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1213B c1213b5 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c1213b5.c(((Long) obj5).longValue());
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1213B c1213b6 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                c1213b6.f15751c.f620b = ((Boolean) obj6).booleanValue();
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        default:
                            C1213B c1213b7 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            try {
                                K13 = AbstractC1198l.m(c1213b7.d((String) obj7, (String) list.get(1)));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForTextureView", StringUtils.EMPTY), (Object) a(), obj, 16);
        if (c1213b != null) {
            final int i11 = 2;
            b11.F(new Z6.b() { // from class: r7.a
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    LongSparseArray longSparseArray;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i11) {
                        case 0:
                            C1213B c1213b2 = c1213b;
                            int i102 = 0;
                            while (true) {
                                try {
                                    longSparseArray = c1213b2.f15749a;
                                } catch (Throwable th) {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                                if (i102 >= longSparseArray.size()) {
                                    longSparseArray.clear();
                                    K8 = AbstractC1198l.m(null);
                                    c3.h(K8);
                                    break;
                                } else {
                                    ((w) longSparseArray.valueAt(i102)).b();
                                    i102++;
                                }
                            }
                        case 1:
                            C1213B c1213b3 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K9 = AbstractC1198l.m(Long.valueOf(c1213b3.a((C1219f) obj3)));
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1213B c1213b4 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K10 = AbstractC1198l.m(c1213b4.b((C1219f) obj4));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1213B c1213b5 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c1213b5.c(((Long) obj5).longValue());
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1213B c1213b6 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                c1213b6.f15751c.f620b = ((Boolean) obj6).booleanValue();
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        default:
                            C1213B c1213b7 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            try {
                                K13 = AbstractC1198l.m(c1213b7.d((String) obj7, (String) list.get(1)));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.dispose", StringUtils.EMPTY), (Object) a(), obj, 16);
        if (c1213b != null) {
            final int i12 = 3;
            b12.F(new Z6.b() { // from class: r7.a
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    LongSparseArray longSparseArray;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i12) {
                        case 0:
                            C1213B c1213b2 = c1213b;
                            int i102 = 0;
                            while (true) {
                                try {
                                    longSparseArray = c1213b2.f15749a;
                                } catch (Throwable th) {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                                if (i102 >= longSparseArray.size()) {
                                    longSparseArray.clear();
                                    K8 = AbstractC1198l.m(null);
                                    c3.h(K8);
                                    break;
                                } else {
                                    ((w) longSparseArray.valueAt(i102)).b();
                                    i102++;
                                }
                            }
                        case 1:
                            C1213B c1213b3 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K9 = AbstractC1198l.m(Long.valueOf(c1213b3.a((C1219f) obj3)));
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1213B c1213b4 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K10 = AbstractC1198l.m(c1213b4.b((C1219f) obj4));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1213B c1213b5 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c1213b5.c(((Long) obj5).longValue());
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1213B c1213b6 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                c1213b6.f15751c.f620b = ((Boolean) obj6).booleanValue();
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        default:
                            C1213B c1213b7 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            try {
                                K13 = AbstractC1198l.m(c1213b7.d((String) obj7, (String) list.get(1)));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.setMixWithOthers", StringUtils.EMPTY), (Object) a(), obj, 16);
        if (c1213b != null) {
            final int i13 = 4;
            b13.F(new Z6.b() { // from class: r7.a
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    LongSparseArray longSparseArray;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i13) {
                        case 0:
                            C1213B c1213b2 = c1213b;
                            int i102 = 0;
                            while (true) {
                                try {
                                    longSparseArray = c1213b2.f15749a;
                                } catch (Throwable th) {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                                if (i102 >= longSparseArray.size()) {
                                    longSparseArray.clear();
                                    K8 = AbstractC1198l.m(null);
                                    c3.h(K8);
                                    break;
                                } else {
                                    ((w) longSparseArray.valueAt(i102)).b();
                                    i102++;
                                }
                            }
                        case 1:
                            C1213B c1213b3 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K9 = AbstractC1198l.m(Long.valueOf(c1213b3.a((C1219f) obj3)));
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1213B c1213b4 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K10 = AbstractC1198l.m(c1213b4.b((C1219f) obj4));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1213B c1213b5 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c1213b5.c(((Long) obj5).longValue());
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1213B c1213b6 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                c1213b6.f15751c.f620b = ((Boolean) obj6).booleanValue();
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        default:
                            C1213B c1213b7 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            try {
                                K13 = AbstractC1198l.m(c1213b7.d((String) obj7, (String) list.get(1)));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        J5.B b14 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.getLookupKeyForAsset", StringUtils.EMPTY), (Object) a(), obj, 16);
        if (c1213b == null) {
            b14.F(null);
        } else {
            final int i14 = 5;
            b14.F(new Z6.b() { // from class: r7.a
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    LongSparseArray longSparseArray;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    switch (i14) {
                        case 0:
                            C1213B c1213b2 = c1213b;
                            int i102 = 0;
                            while (true) {
                                try {
                                    longSparseArray = c1213b2.f15749a;
                                } catch (Throwable th) {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                                if (i102 >= longSparseArray.size()) {
                                    longSparseArray.clear();
                                    K8 = AbstractC1198l.m(null);
                                    c3.h(K8);
                                    break;
                                } else {
                                    ((w) longSparseArray.valueAt(i102)).b();
                                    i102++;
                                }
                            }
                        case 1:
                            C1213B c1213b3 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K9 = AbstractC1198l.m(Long.valueOf(c1213b3.a((C1219f) obj3)));
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1213B c1213b4 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                K10 = AbstractC1198l.m(c1213b4.b((C1219f) obj4));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1213B c1213b5 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                c1213b5.c(((Long) obj5).longValue());
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1213B c1213b6 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                c1213b6.f15751c.f620b = ((Boolean) obj6).booleanValue();
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        default:
                            C1213B c1213b7 = c1213b;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.String");
                            try {
                                K13 = AbstractC1198l.m(c1213b7.d((String) obj7, (String) list.get(1)));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                    }
                }
            });
        }
    }
}
