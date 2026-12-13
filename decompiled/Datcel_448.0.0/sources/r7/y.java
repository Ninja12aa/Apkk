package r7;

import C0.L;
import R2.C;
import android.util.Log;
import java.util.List;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import v0.C1344G;
import x7.C1499h;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ y f15819a = new y();

    /* renamed from: b, reason: collision with root package name */
    public static final C1499h f15820b = AbstractC1032b.D(new L6.a(5));

    public static Z6.n a() {
        return (Z6.n) f15820b.getValue();
    }

    public static void b(Z6.f binaryMessenger, final w wVar, String messageChannelSuffix) {
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        kotlin.jvm.internal.k.f(messageChannelSuffix, "messageChannelSuffix");
        String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : StringUtils.EMPTY;
        Object obj = null;
        J5.B b9 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i9 = 1;
            b9.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i9) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i10 = 2;
            b10.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i10) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i11 = 3;
            b11.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i11) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i12 = 4;
            b12.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i12) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i13 = 5;
            b13.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i13) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        J5.B b14 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i14 = 6;
            b14.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i14) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        J5.B b15 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getCurrentPosition", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i15 = 7;
            b15.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i15) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        J5.B b16 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getBufferedPosition", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i16 = 8;
            b16.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i16) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        J5.B b17 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getAudioTracks", concat), (Object) a(), obj, 16);
        if (wVar != null) {
            final int i17 = 9;
            b17.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i17) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        } else {
            b17.F(null);
        }
        J5.B b18 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.selectAudioTrack", concat), (Object) a(), obj, 16);
        if (wVar == null) {
            b18.F(null);
        } else {
            final int i18 = 0;
            b18.F(new Z6.b() { // from class: r7.x
                @Override // Z6.b
                public final void t(Object obj2, C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    switch (i18) {
                        case 0:
                            w wVar2 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                wVar2.d(longValue, ((Long) obj4).longValue());
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            w wVar3 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                wVar3.getClass();
                                ((L) wVar3.f15815e).O(booleanValue ? 2 : 0);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            w wVar4 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                wVar4.getClass();
                                ((L) wVar4.f15815e).S((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            w wVar5 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                wVar5.getClass();
                                ((L) wVar5.f15815e).N(new C1344G((float) doubleValue2));
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            try {
                                com.google.crypto.tink.internal.g gVar = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar.getClass();
                                L l = (L) gVar;
                                l.Y();
                                l.V(1, true);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            try {
                                com.google.crypto.tink.internal.g gVar2 = (com.google.crypto.tink.internal.g) wVar.f15815e;
                                gVar2.getClass();
                                L l8 = (L) gVar2;
                                l8.Y();
                                l8.V(1, false);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            w wVar6 = wVar;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj8).longValue();
                            try {
                                com.google.crypto.tink.internal.g gVar3 = (com.google.crypto.tink.internal.g) wVar6.f15815e;
                                gVar3.getClass();
                                gVar3.h(((L) gVar3).s(), longValue2, false);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            try {
                                K15 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).t()));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            try {
                                K16 = AbstractC1198l.m(Long.valueOf(((L) wVar.f15815e).o()));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        default:
                            try {
                                K17 = AbstractC1198l.m(wVar.c());
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                    }
                }
            });
        }
    }
}
