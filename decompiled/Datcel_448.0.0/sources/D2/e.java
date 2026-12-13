package D2;

import B2.x;
import J2.C0091s;
import J2.EnumC0090q;
import J2.U;
import J5.B;
import U.D;
import U.L;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.WebSettings;
import android.widget.TextView;
import b4.C0443a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.json.JSONArray;
import org.json.JSONObject;
import q.Z;
import q2.C1156a;
import q2.I;
import q2.s;
import q2.y;
import q2.z;
import r2.AbstractC1198l;
import u7.C1326p;
import w6.AbstractC1422b;
import z4.AbstractC1559e;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f1397a;

    public static TypedValue A(int i9, Context context, String str) {
        TypedValue x8 = x(context, i9);
        if (x8 != null) {
            return x8;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i9)));
    }

    public static long B(long j9, long j10) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j9) + Long.numberOfLeadingZeros(j9);
        if (numberOfLeadingZeros > 65) {
            return j9 * j10;
        }
        long j11 = ((j9 ^ j10) >>> 63) + Long.MAX_VALUE;
        if (!((numberOfLeadingZeros < 64) | ((j10 == Long.MIN_VALUE) & (j9 < 0)))) {
            long j12 = j9 * j10;
            if (j9 == 0 || j12 / j9 == j10) {
                return j12;
            }
        }
        return j11;
    }

    public static void C(TextView textView, int i9) {
        x.d(i9);
        if (Build.VERSION.SDK_INT >= 28) {
            M.b.m(textView, i9);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i9 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), i9 + i10, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void D(TextView textView, int i9) {
        x.d(i9);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i9 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i9 - i10);
        }
    }

    public static void E(TextView textView, int i9) {
        x.d(i9);
        if (i9 != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i9 - r0, 1.0f);
        }
    }

    public static void F(View view, i4.g gVar) {
        C0443a c0443a = gVar.f12493a.f12470b;
        if (c0443a == null || !c0443a.f9418a) {
            return;
        }
        float f9 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = L.f6624a;
            f9 += D.e((View) parent);
        }
        i4.f fVar = gVar.f12493a;
        if (fVar.l != f9) {
            fVar.l = f9;
            gVar.m();
        }
    }

    public static void G(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.h()) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(com.google.android.gms.common.internal.D.k(status));
        }
    }

    public static void H(Z6.f binaryMessenger, final C1326p c1326p) {
        C4.k kVar;
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        Z6.n fVar = (c1326p == null || (kVar = c1326p.f16692a) == null) ? new defpackage.f(2) : kVar.n();
        Object obj = null;
        B b9 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDomStorageEnabled", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i9) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptCanOpenWindowsAutomatically", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i10 = 15;
            b10.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i10) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportMultipleWindows", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i11 = 16;
            b11.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i11) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setJavaScriptEnabled", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i12 = 1;
            b12.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i12) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUserAgentString", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i13 = 2;
            b13.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i13) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        B b14 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMediaPlaybackRequiresUserGesture", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i14 = 3;
            b14.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i14) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        B b15 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setSupportZoom", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i15 = 4;
            b15.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i15) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        B b16 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setLoadWithOverviewMode", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i16 = 5;
            b16.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i16) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        B b17 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setUseWideViewPort", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i17 = 6;
            b17.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i17) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b17.F(null);
        }
        B b18 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setDisplayZoomControls", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i18 = 7;
            b18.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i18) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b18.F(null);
        }
        B b19 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setBuiltInZoomControls", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i19 = 8;
            b19.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i19) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b19.F(null);
        }
        B b20 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowFileAccess", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i20 = 9;
            b20.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i20) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b20.F(null);
        }
        B b21 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setAllowContentAccess", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i21 = 10;
            b21.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i21) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b21.F(null);
        }
        B b22 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setGeolocationEnabled", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i22 = 11;
            b22.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i22) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b22.F(null);
        }
        B b23 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setTextZoom", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i23 = 12;
            b23.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i23) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b23.F(null);
        }
        B b24 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.getUserAgentString", (Object) fVar, obj, 16);
        if (c1326p != null) {
            final int i24 = 13;
            b24.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i24) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        } else {
            b24.F(null);
        }
        B b25 = new B((Object) binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebSettings.setMixedContentMode", (Object) fVar, obj, 16);
        if (c1326p == null) {
            b25.F(null);
        } else {
            final int i25 = 14;
            b25.F(new Z6.b() { // from class: u7.I
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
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
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    List K23;
                    List K24;
                    switch (i25) {
                        case 0:
                            C1326p c1326p2 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings = (WebSettings) obj3;
                            Object obj4 = list.get(1);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj4).booleanValue();
                            try {
                                c1326p2.getClass();
                                webSettings.setDomStorageEnabled(booleanValue);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                if (th instanceof C1311a) {
                                    C1311a c1311a = th;
                                    K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                                } else {
                                    K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                                }
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            C1326p c1326p3 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings2 = (WebSettings) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj6).booleanValue();
                            try {
                                c1326p3.getClass();
                                webSettings2.setJavaScriptEnabled(booleanValue2);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1311a) {
                                    C1311a c1311a2 = th2;
                                    K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                                } else {
                                    K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                                }
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            C1326p c1326p4 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings3 = (WebSettings) obj7;
                            String str = (String) list3.get(1);
                            try {
                                c1326p4.getClass();
                                webSettings3.setUserAgentString(str);
                                K10 = AbstractC1198l.m(null);
                            } catch (Throwable th3) {
                                if (th3 instanceof C1311a) {
                                    C1311a c1311a3 = th3;
                                    K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                                } else {
                                    K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                                }
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            C1326p c1326p5 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings4 = (WebSettings) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue3 = ((Boolean) obj9).booleanValue();
                            try {
                                c1326p5.getClass();
                                webSettings4.setMediaPlaybackRequiresUserGesture(booleanValue3);
                                K11 = AbstractC1198l.m(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1311a) {
                                    C1311a c1311a4 = th4;
                                    K11 = y7.h.K(c1311a4.f16648a, c1311a4.f16649b, c1311a4.f16650c);
                                } else {
                                    K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                                }
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            C1326p c1326p6 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings5 = (WebSettings) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue4 = ((Boolean) obj11).booleanValue();
                            try {
                                c1326p6.getClass();
                                webSettings5.setSupportZoom(booleanValue4);
                                K12 = AbstractC1198l.m(null);
                            } catch (Throwable th5) {
                                if (th5 instanceof C1311a) {
                                    C1311a c1311a5 = th5;
                                    K12 = y7.h.K(c1311a5.f16648a, c1311a5.f16649b, c1311a5.f16650c);
                                } else {
                                    K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                                }
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            C1326p c1326p7 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings6 = (WebSettings) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue5 = ((Boolean) obj13).booleanValue();
                            try {
                                c1326p7.getClass();
                                webSettings6.setLoadWithOverviewMode(booleanValue5);
                                K13 = AbstractC1198l.m(null);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1311a) {
                                    C1311a c1311a6 = th6;
                                    K13 = y7.h.K(c1311a6.f16648a, c1311a6.f16649b, c1311a6.f16650c);
                                } else {
                                    K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                                }
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            C1326p c1326p8 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings7 = (WebSettings) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue6 = ((Boolean) obj15).booleanValue();
                            try {
                                c1326p8.getClass();
                                webSettings7.setUseWideViewPort(booleanValue6);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1311a) {
                                    C1311a c1311a7 = th7;
                                    K14 = y7.h.K(c1311a7.f16648a, c1311a7.f16649b, c1311a7.f16650c);
                                } else {
                                    K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                                }
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            C1326p c1326p9 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings8 = (WebSettings) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue7 = ((Boolean) obj17).booleanValue();
                            try {
                                c1326p9.getClass();
                                webSettings8.setDisplayZoomControls(booleanValue7);
                                K15 = AbstractC1198l.m(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1311a) {
                                    C1311a c1311a8 = th8;
                                    K15 = y7.h.K(c1311a8.f16648a, c1311a8.f16649b, c1311a8.f16650c);
                                } else {
                                    K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                                }
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            C1326p c1326p10 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj18 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings9 = (WebSettings) obj18;
                            Object obj19 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue8 = ((Boolean) obj19).booleanValue();
                            try {
                                c1326p10.getClass();
                                webSettings9.setBuiltInZoomControls(booleanValue8);
                                K16 = AbstractC1198l.m(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1311a) {
                                    C1311a c1311a9 = th9;
                                    K16 = y7.h.K(c1311a9.f16648a, c1311a9.f16649b, c1311a9.f16650c);
                                } else {
                                    K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                                }
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            C1326p c1326p11 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj20 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings10 = (WebSettings) obj20;
                            Object obj21 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue9 = ((Boolean) obj21).booleanValue();
                            try {
                                c1326p11.getClass();
                                webSettings10.setAllowFileAccess(booleanValue9);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1311a) {
                                    C1311a c1311a10 = th10;
                                    K17 = y7.h.K(c1311a10.f16648a, c1311a10.f16649b, c1311a10.f16650c);
                                } else {
                                    K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                                }
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            C1326p c1326p12 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj22 = list11.get(0);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings11 = (WebSettings) obj22;
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue10 = ((Boolean) obj23).booleanValue();
                            try {
                                c1326p12.getClass();
                                webSettings11.setAllowContentAccess(booleanValue10);
                                K18 = AbstractC1198l.m(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1311a) {
                                    C1311a c1311a11 = th11;
                                    K18 = y7.h.K(c1311a11.f16648a, c1311a11.f16649b, c1311a11.f16650c);
                                } else {
                                    K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                                }
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            C1326p c1326p13 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj24 = list12.get(0);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings12 = (WebSettings) obj24;
                            Object obj25 = list12.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue11 = ((Boolean) obj25).booleanValue();
                            try {
                                c1326p13.getClass();
                                webSettings12.setGeolocationEnabled(booleanValue11);
                                K19 = AbstractC1198l.m(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1311a) {
                                    C1311a c1311a12 = th12;
                                    K19 = y7.h.K(c1311a12.f16648a, c1311a12.f16649b, c1311a12.f16650c);
                                } else {
                                    K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                                }
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            C1326p c1326p14 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj26 = list13.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings13 = (WebSettings) obj26;
                            Object obj27 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj27).longValue();
                            try {
                                c1326p14.getClass();
                                webSettings13.setTextZoom((int) longValue);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1311a) {
                                    C1311a c1311a13 = th13;
                                    K20 = y7.h.K(c1311a13.f16648a, c1311a13.f16649b, c1311a13.f16650c);
                                } else {
                                    K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                                }
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            C1326p c1326p15 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj28 = ((List) obj2).get(0);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings14 = (WebSettings) obj28;
                            try {
                                c1326p15.getClass();
                                K21 = AbstractC1198l.m(webSettings14.getUserAgentString());
                            } catch (Throwable th14) {
                                if (th14 instanceof C1311a) {
                                    C1311a c1311a14 = th14;
                                    K21 = y7.h.K(c1311a14.f16648a, c1311a14.f16649b, c1311a14.f16650c);
                                } else {
                                    K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                                }
                            }
                            c3.h(K21);
                            break;
                        case 14:
                            C1326p c1326p16 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list14 = (List) obj2;
                            Object obj29 = list14.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings15 = (WebSettings) obj29;
                            Object obj30 = list14.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.MixedContentMode");
                            EnumC1331u enumC1331u = (EnumC1331u) obj30;
                            try {
                                c1326p16.getClass();
                                int ordinal = enumC1331u.ordinal();
                                if (ordinal == 0) {
                                    webSettings15.setMixedContentMode(0);
                                } else if (ordinal == 1) {
                                    webSettings15.setMixedContentMode(2);
                                } else if (ordinal == 2) {
                                    webSettings15.setMixedContentMode(1);
                                }
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1311a) {
                                    C1311a c1311a15 = th15;
                                    K22 = y7.h.K(c1311a15.f16648a, c1311a15.f16649b, c1311a15.f16650c);
                                } else {
                                    K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                                }
                            }
                            c3.h(K22);
                            break;
                        case 15:
                            C1326p c1326p17 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj31 = list15.get(0);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings16 = (WebSettings) obj31;
                            Object obj32 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue12 = ((Boolean) obj32).booleanValue();
                            try {
                                c1326p17.getClass();
                                webSettings16.setJavaScriptCanOpenWindowsAutomatically(booleanValue12);
                                K23 = AbstractC1198l.m(null);
                            } catch (Throwable th16) {
                                if (th16 instanceof C1311a) {
                                    C1311a c1311a16 = th16;
                                    K23 = y7.h.K(c1311a16.f16648a, c1311a16.f16649b, c1311a16.f16650c);
                                } else {
                                    K23 = y7.h.K(th16.getClass().getSimpleName(), th16.toString(), U4.e.i("Cause: ", th16.getCause(), ", Stacktrace: ", Log.getStackTraceString(th16)));
                                }
                            }
                            c3.h(K23);
                            break;
                        default:
                            C1326p c1326p18 = c1326p;
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list16 = (List) obj2;
                            Object obj33 = list16.get(0);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type android.webkit.WebSettings");
                            WebSettings webSettings17 = (WebSettings) obj33;
                            Object obj34 = list16.get(1);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue13 = ((Boolean) obj34).booleanValue();
                            try {
                                c1326p18.getClass();
                                webSettings17.setSupportMultipleWindows(booleanValue13);
                                K24 = AbstractC1198l.m(null);
                            } catch (Throwable th17) {
                                if (th17 instanceof C1311a) {
                                    C1311a c1311a17 = th17;
                                    K24 = y7.h.K(c1311a17.f16648a, c1311a17.f16649b, c1311a17.f16650c);
                                } else {
                                    K24 = y7.h.K(th17.getClass().getSimpleName(), th17.toString(), U4.e.i("Cause: ", th17.getCause(), ", Stacktrace: ", Log.getStackTraceString(th17)));
                                }
                            }
                            c3.h(K24);
                            break;
                    }
                }
            });
        }
    }

    public static ActionMode.Callback I(ActionMode.Callback callback) {
        return (!(callback instanceof X.i) || Build.VERSION.SDK_INT < 26) ? callback : ((X.i) callback).f7325a;
    }

    public static Object J(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if (obj instanceof JSONArray) {
            return obj;
        }
        if (obj instanceof JSONObject) {
            return obj;
        }
        if (obj.equals(JSONObject.NULL)) {
            return obj;
        }
        if (obj instanceof Collection) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(J(it.next()));
            }
            return jSONArray;
        }
        if (obj.getClass().isArray()) {
            JSONArray jSONArray2 = new JSONArray();
            int length = Array.getLength(obj);
            for (int i9 = 0; i9 < length; i9++) {
                jSONArray2.put(J(Array.get(obj, i9)));
            }
            return jSONArray2;
        }
        if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONObject.put((String) entry.getKey(), J(entry.getValue()));
            }
            return jSONObject;
        }
        if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short)) {
            return obj;
        }
        if (obj instanceof String) {
            return obj;
        }
        if (obj.getClass().getPackage().getName().startsWith("java.")) {
            return obj.toString();
        }
        return null;
    }

    public static ActionMode.Callback K(ActionMode.Callback callback, TextView textView) {
        int i9 = Build.VERSION.SDK_INT;
        return (i9 < 26 || i9 > 27 || (callback instanceof X.i) || callback == null) ? callback : new X.i(callback, textView);
    }

    public static long f(long j9, long j10) {
        long j11 = j9 + j10;
        if (((j9 ^ j10) < 0) || ((j9 ^ j11) >= 0)) {
            return j11;
        }
        StringBuilder sb = new StringBuilder("overflow: checkedAdd(");
        sb.append(j9);
        sb.append(", ");
        throw new ArithmeticException(U4.e.j(sb, j10, ")"));
    }

    public static void g(A0.h hVar) {
        if (hVar != null) {
            try {
                hVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public static x h(int i9) {
        return i9 != 0 ? i9 != 1 ? new i4.i() : new i4.d() : new i4.i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r8 > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r8 < 0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long i(long j9, long j10, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j11 = j9 / j10;
        long j12 = j9 - (j10 * j11);
        if (j12 != 0) {
            int i9 = ((int) ((j9 ^ j10) >> 63)) | 1;
            switch (AbstractC1559e.f18049a[roundingMode.ordinal()]) {
                case 1:
                    if (j12 != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                case 3:
                    break;
                case 4:
                    return j11 + i9;
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                    long abs = Math.abs(j12);
                    long abs2 = abs - (Math.abs(j10) - abs);
                    return abs2 != 0 ? j11 : j11;
                default:
                    throw new AssertionError();
            }
        }
    }

    public static final void l(Throwable th) {
        HashMap hashMap;
        EnumC0090q feature;
        if (f1397a) {
            HashSet hashSet = new HashSet();
            StackTraceElement[] stackTrace = th.getStackTrace();
            kotlin.jvm.internal.k.e(stackTrace, "e.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                kotlin.jvm.internal.k.e(className, "it.className");
                synchronized (C0091s.f3615a) {
                    hashMap = C0091s.f3616b;
                    if (hashMap.isEmpty()) {
                        hashMap.put(EnumC0090q.AAM, new String[]{"com.facebook.appevents.aam."});
                        hashMap.put(EnumC0090q.CodelessEvents, new String[]{"com.facebook.appevents.codeless."});
                        hashMap.put(EnumC0090q.CloudBridge, new String[]{"com.facebook.appevents.cloudbridge."});
                        hashMap.put(EnumC0090q.ErrorReport, new String[]{"com.facebook.internal.instrument.errorreport."});
                        hashMap.put(EnumC0090q.AnrReport, new String[]{"com.facebook.internal.instrument.anrreport."});
                        hashMap.put(EnumC0090q.PrivacyProtection, new String[]{"com.facebook.appevents.ml."});
                        hashMap.put(EnumC0090q.SuggestedEvents, new String[]{"com.facebook.appevents.suggestedevents."});
                        hashMap.put(EnumC0090q.RestrictiveDataFiltering, new String[]{"com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager"});
                        hashMap.put(EnumC0090q.IntelligentIntegrity, new String[]{"com.facebook.appevents.integrity.IntegrityManager"});
                        hashMap.put(EnumC0090q.ProtectedMode, new String[]{"com.facebook.appevents.integrity.ProtectedModeManager"});
                        hashMap.put(EnumC0090q.MACARuleMatching, new String[]{"com.facebook.appevents.integrity.MACARuleMatchingManager"});
                        hashMap.put(EnumC0090q.BlocklistEvents, new String[]{"com.facebook.appevents.integrity.BlocklistEventsManager"});
                        hashMap.put(EnumC0090q.FilterRedactedEvents, new String[]{"com.facebook.appevents.integrity.RedactedEventsManager"});
                        hashMap.put(EnumC0090q.FilterSensitiveParams, new String[]{"com.facebook.appevents.integrity.SensitiveParamsManager"});
                        hashMap.put(EnumC0090q.EventDeactivation, new String[]{"com.facebook.appevents.eventdeactivation."});
                        hashMap.put(EnumC0090q.OnDeviceEventProcessing, new String[]{"com.facebook.appevents.ondeviceprocessing."});
                        hashMap.put(EnumC0090q.IapLogging, new String[]{"com.facebook.appevents.iap."});
                        hashMap.put(EnumC0090q.Monitoring, new String[]{"com.facebook.internal.logging.monitor"});
                        hashMap.put(EnumC0090q.GPSARATriggers, new String[]{"com.facebook.appevents.gps.ara.GpsARAManager"});
                        hashMap.put(EnumC0090q.GPSPACAProcessing, new String[]{"com.facebook.appevents.gps.pa.PACustomAudienceClient"});
                        hashMap.put(EnumC0090q.GPSTopicsObservation, new String[]{"com.facebook.appevents.gps.topics.GpsTopicsManager"});
                    }
                }
                Iterator it = hashMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        feature = EnumC0090q.Unknown;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    feature = (EnumC0090q) entry.getKey();
                    for (String str : (String[]) entry.getValue()) {
                        if (P7.p.D(className, str)) {
                            break;
                        }
                    }
                }
                if (feature != EnumC0090q.Unknown) {
                    kotlin.jvm.internal.k.f(feature, "feature");
                    s.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).edit().putString("FBSDKFeature" + feature, "18.1.3").apply();
                    hashSet.add(feature.toString());
                }
            }
            s sVar = s.f15565a;
            if (!I.c() || hashSet.isEmpty()) {
                return;
            }
            JSONArray jSONArray = new JSONArray((Collection) hashSet);
            L2.d dVar = new L2.d();
            dVar.f4320b = L2.b.f4312b;
            Long valueOf = Long.valueOf(System.currentTimeMillis() / PipesIterator.DEFAULT_QUEUE_SIZE);
            dVar.f4325g = valueOf;
            dVar.f4321c = jSONArray;
            StringBuffer stringBuffer = new StringBuffer("analysis_log_");
            stringBuffer.append(String.valueOf(valueOf));
            stringBuffer.append(".json");
            String stringBuffer2 = stringBuffer.toString();
            kotlin.jvm.internal.k.e(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
            dVar.f4319a = stringBuffer2;
            dVar.b();
        }
    }

    public static long m(long j9, long j10) {
        D3.c.k("a", j9);
        D3.c.k("b", j10);
        if (j9 == 0) {
            return j10;
        }
        if (j10 == 0) {
            return j9;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j9);
        long j11 = j9 >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j10);
        long j12 = j10 >> numberOfTrailingZeros2;
        while (j11 != j12) {
            long j13 = j11 - j12;
            long j14 = (j13 >> 63) & j13;
            long j15 = (j13 - j14) - j14;
            j12 += j14;
            j11 = j15 >> Long.numberOfTrailingZeros(j15);
        }
        return j11 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    public static final View n(Activity activity) {
        if (O2.a.b(e.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            O2.a.a(th, e.class);
            return null;
        }
    }

    public static S.d o(Z z8) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 28) {
            return new S.d(M.b.j(z8));
        }
        TextPaint textPaint = new TextPaint(z8.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = z8.getBreakStrategy();
        int hyphenationFrequency = z8.getHyphenationFrequency();
        if (z8.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            if (i9 < 28 || (z8.getInputType() & 15) != 3) {
                boolean z9 = z8.getLayoutDirection() == 1;
                switch (z8.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case 6:
                        break;
                    case 7:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z9) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            } else {
                byte directionality = Character.getDirectionality(M.b.b(DecimalFormatSymbols.getInstance(z8.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            }
        }
        return new S.d(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static boolean p(int i9) {
        return (i9 & 32768) != 0;
    }

    public static final boolean q() {
        String FINGERPRINT = Build.FINGERPRINT;
        kotlin.jvm.internal.k.e(FINGERPRINT, "FINGERPRINT");
        if (P7.p.D(FINGERPRINT, "generic") || P7.p.D(FINGERPRINT, "unknown")) {
            return true;
        }
        String MODEL = Build.MODEL;
        kotlin.jvm.internal.k.e(MODEL, "MODEL");
        if (P7.h.E(MODEL, "google_sdk") || P7.h.E(MODEL, "Emulator") || P7.h.E(MODEL, "Android SDK built for x86")) {
            return true;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        kotlin.jvm.internal.k.e(MANUFACTURER, "MANUFACTURER");
        if (P7.h.E(MANUFACTURER, "Genymotion")) {
            return true;
        }
        String BRAND = Build.BRAND;
        kotlin.jvm.internal.k.e(BRAND, "BRAND");
        if (P7.p.D(BRAND, "generic")) {
            String DEVICE = Build.DEVICE;
            kotlin.jvm.internal.k.e(DEVICE, "DEVICE");
            if (P7.p.D(DEVICE, "generic")) {
                return true;
            }
        }
        return "google_sdk".equals(Build.PRODUCT);
    }

    public static boolean r(int i9) {
        if (i9 != 15 && i9 != 255) {
            if (i9 == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i9 != 32783) {
                return i9 == 33023 || i9 == 0;
            }
            int i10 = Build.VERSION.SDK_INT;
            return i10 < 28 || i10 > 29;
        }
        return true;
    }

    public static final z s(C1156a c1156a, Uri uri, U u6) {
        String path = uri.getPath();
        boolean equalsIgnoreCase = "file".equalsIgnoreCase(uri.getScheme());
        q2.D d4 = q2.D.f15448b;
        if (equalsIgnoreCase && path != null) {
            y yVar = new y(ParcelFileDescriptor.open(new File(path), 268435456));
            Bundle bundle = new Bundle(1);
            bundle.putParcelable("file", yVar);
            return new z(c1156a, "me/staging_resources", bundle, d4, u6);
        }
        if (!"content".equalsIgnoreCase(uri.getScheme())) {
            throw new q2.m("The image Uri must be either a file:// or content:// Uri");
        }
        y yVar2 = new y(uri);
        Bundle bundle2 = new Bundle(1);
        bundle2.putParcelable("file", yVar2);
        return new z(c1156a, "me/staging_resources", bundle2, d4, u6);
    }

    public static void t(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final String w(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        kotlin.jvm.internal.k.e(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static TypedValue x(Context context, int i9) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean y(Context context, int i9, boolean z8) {
        TypedValue x8 = x(context, i9);
        return (x8 == null || x8.type != 18) ? z8 : x8.data != 0;
    }

    public static int z(byte[] bArr, int i9) {
        int i10;
        String[] split;
        String str;
        String str2;
        String str3;
        if (bArr != null) {
            AbstractC1422b.b("printer status", 5, "length\t" + bArr.length + "\nhex:\n" + x.a(bArr));
            if (i9 != 0) {
                int d4 = B.j.d(i9);
                if (d4 == 0) {
                    byte b9 = bArr[0];
                    if (b9 != 18) {
                        if ((b9 & 32) > 0) {
                            return -2;
                        }
                        if ((b9 & 4) > 0) {
                            return -3;
                        }
                        if ((b9 & 64) > 0) {
                            return -4;
                        }
                        return bArr[0] & ForkServer.ERROR;
                    }
                }
                if (d4 == 1) {
                    byte b10 = bArr[0];
                    if (b10 != 0) {
                        if ((b10 & 32) <= 0) {
                            if ((b10 & 4) > 0) {
                                return -2;
                            }
                            if ((b10 & 1) > 0) {
                                return -3;
                            }
                            if ((b10 & 128) > 0) {
                                return -4;
                            }
                            if ((b10 & 2) > 0) {
                                return -5;
                            }
                            if ((b10 & 3) > 0) {
                                return -6;
                            }
                            if ((b10 & 5) > 0) {
                                return -7;
                            }
                            if ((b10 & 8) > 0) {
                                return -8;
                            }
                            if ((b10 & 9) > 0) {
                                return -9;
                            }
                            if ((b10 & 10) > 0) {
                                return -10;
                            }
                            if ((b10 & 11) > 0) {
                                return -11;
                            }
                            if ((b10 & 12) > 0) {
                                return -12;
                            }
                            if ((b10 & 13) > 0) {
                                return -13;
                            }
                            if ((b10 & 16) > 0) {
                                return -14;
                            }
                            return bArr[0] & ForkServer.ERROR;
                        }
                        return 1;
                    }
                }
                if (d4 == 2) {
                    byte b11 = bArr[0];
                    if (b11 != 0) {
                        if ((b11 & 1) <= 0) {
                            if (b11 == 2) {
                                return -2;
                            }
                            if (b11 == 4) {
                                return -3;
                            }
                            if (b11 == 6) {
                                return -4;
                            }
                            return bArr[0] & ForkServer.ERROR;
                        }
                        return 1;
                    }
                }
                if (d4 == 3) {
                    try {
                        String str4 = new String(bArr);
                        AbstractC1422b.a("zpl status:\n".concat(str4));
                        split = str4.split("\r\n");
                        String[] split2 = split[0].split(",");
                        String str5 = split2[0];
                        str = split2[1];
                        str2 = split2[2];
                        String str6 = split2[3];
                        String str7 = split2[4];
                        String str8 = split2[5];
                        String str9 = split2[6];
                        String str10 = split2[7];
                        String str11 = split2[8];
                        String str12 = split2[9];
                        String str13 = split2[10];
                        str3 = split2[11];
                        i10 = -1;
                    } catch (Exception e9) {
                        e = e9;
                        i10 = -1;
                    }
                    try {
                        String[] split3 = split[1].split(",");
                        String str14 = split3[0];
                        String str15 = split3[1];
                        String str16 = split3[2];
                        String str17 = split3[3];
                        String str18 = split3[4];
                        String str19 = split3[5];
                        String str20 = split3[6];
                        String str21 = split3[7];
                        String str22 = split3[8];
                        String str23 = split3[9];
                        String str24 = split3[10];
                        split[2].split(",");
                        if (str16.contains("1")) {
                            return -3;
                        }
                        if (str.contains("1")) {
                            return -2;
                        }
                        if (str2.contains("1")) {
                            return -14;
                        }
                        if (str3.contains("1")) {
                            return -4;
                        }
                        return str17.contains("1") ? -8 : 0;
                    } catch (Exception e10) {
                        e = e10;
                        AbstractC1422b.a("ZPL状态解析失败" + e.getMessage());
                        return i10;
                    }
                }
                return bArr[0] & ForkServer.ERROR;
            }
        }
        return -1;
    }

    public abstract View u(int i9);

    public abstract boolean v();
}
