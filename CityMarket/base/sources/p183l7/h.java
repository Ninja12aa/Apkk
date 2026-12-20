package p183l7;

import I7.d;
import O.n0;
import W5.InterfaceC1241f;
import W7.f;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.util.JsonReader;
import android.view.View;
import androidx.camera.core.impl.SurfaceConfig;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.crashlytics.internal.model.y;
import com.google.firebase.crashlytics.internal.model.z;
import java.io.IOException;
import java.util.List;
import p168k9.b;
import p261q7.e;
import p308t6.l;
import p388y7.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements f.a, e, InterfaceC1241f, Ic.f, l.a, a.InterfaceC0503a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33082a;

    public /* synthetic */ h(int i10) {
        this.f33082a = i10;
    }

    public static int e(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static int f(int i10, int i11, boolean z10) {
        return (Boolean.hashCode(z10) + i10) * i11;
    }

    public static String g(StringBuilder sb2, int i10, String str) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String h(StringBuilder sb2, String str, char c10) {
        sb2.append(str);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String i(StringBuilder sb2, String str, int i10) {
        sb2.append(str);
        sb2.append(i10);
        return sb2.toString();
    }

    public static void j(n0 n0Var, SurfaceConfig surfaceConfig, SurfaceConfig.a aVar, SurfaceConfig.ConfigType configType, SurfaceConfig.ConfigSize configSize) {
        n0Var.a(surfaceConfig);
        n0Var.a(SurfaceConfig.a.b(aVar, configType, configSize));
    }

    public static void k(b bVar, Class cls, Class cls2, Class cls3, Class cls4) {
        bVar.b(cls).a(cls2);
        bVar.b(cls3).a(cls4);
    }

    @Override // p261q7.e
    public List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // Ic.f
    public void accept(Object obj) {
        Throwable cause;
        Throwable th = (Throwable) obj;
        switch (this.f33082a) {
            case 5:
                p282rc.b bVar = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Item Detail Loaded error: ", th.getMessage()));
                break;
            case 6:
                p282rc.b bVar2 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Search Result Click error: ", th.getMessage()));
                break;
            case 7:
                p282rc.b bVar3 = p282rc.b.f35679a;
                if ((th instanceof Hc.f) && (cause = th.getCause()) != null) {
                    th = cause;
                }
                boolean z10 = th instanceof InterruptedException;
                p282rc.b bVar4 = p282rc.b.f35679a;
                if (z10) {
                    Thread.currentThread().interrupt();
                    Ac.a.c(bVar4, "Constructor.io: Non-fatal interrupted error: " + th.getMessage());
                } else if (!(th instanceof IOException)) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = Thread.currentThread().getUncaughtExceptionHandler();
                    if (uncaughtExceptionHandler == null) {
                        uncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                    }
                    if (uncaughtExceptionHandler == null) {
                        Ac.a.c(bVar4, "Constructor.io: Undeliverable unexpected exception (no uncaught handler): " + th);
                    } else {
                        uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
                    }
                } else {
                    Ac.a.c(bVar4, "Constructor.io: Non-fatal network error: " + th.getClass().getSimpleName() + " - " + th.getMessage());
                }
                break;
            case 8:
                p282rc.b bVar5 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Session Start event error: ", th.getMessage()));
                break;
            case 9:
                p282rc.b bVar6 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Search Results Loaded error: ", th.getMessage()));
                break;
            default:
                p282rc.b bVar7 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Input Focus event error: ", th.getMessage()));
                break;
        }
    }

    @Override // p388y7.a.InterfaceC0503a
    public Object b(JsonReader jsonReader) throws IOException {
        switch (this.f33082a) {
            case 16:
                d dVar = a.f37852a;
                y.b bVar = new y.b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "parameterKey":
                            String strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                throw new NullPointerException("Null parameterKey");
                            }
                            bVar.f22054b = strNextString;
                            break;
                            break;
                        case "templateVersion":
                            bVar.f22056d = jsonReader.nextLong();
                            bVar.f22057e = (byte) (bVar.f22057e | 1);
                            break;
                        case "rolloutVariant":
                            z.b bVar2 = new z.b();
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                String strNextName2 = jsonReader.nextName();
                                strNextName2.getClass();
                                if (strNextName2.equals("variantId")) {
                                    String strNextString2 = jsonReader.nextString();
                                    if (strNextString2 == null) {
                                        throw new NullPointerException("Null variantId");
                                    }
                                    bVar2.f22061b = strNextString2;
                                } else if (strNextName2.equals("rolloutId")) {
                                    String strNextString3 = jsonReader.nextString();
                                    if (strNextString3 == null) {
                                        throw new NullPointerException("Null rolloutId");
                                    }
                                    bVar2.f22060a = strNextString3;
                                } else {
                                    jsonReader.skipValue();
                                }
                            }
                            jsonReader.endObject();
                            bVar.f22053a = bVar2.a();
                            break;
                        case "parameterValue":
                            String strNextString4 = jsonReader.nextString();
                            if (strNextString4 == null) {
                                throw new NullPointerException("Null parameterValue");
                            }
                            bVar.f22055c = strNextString4;
                            break;
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return bVar.a();
            default:
                return a.a(jsonReader);
        }
    }

    @Override // W7.f.a
    public String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    @Override // t6.l.a
    public void d(ValueAnimator valueAnimator, View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    @Override // W5.InterfaceC1241f
    public void onFailure(Exception exc) {
        p293s7.f.f35828b.c("Error fetching settings.", exc);
    }
}
