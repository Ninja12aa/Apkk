package p246p8;

import I7.d;
import Ic.f;
import N7.b;
import O.n0;
import android.animation.ValueAnimator;
import android.os.Parcel;
import android.util.JsonReader;
import android.util.Log;
import android.view.View;
import androidx.camera.core.impl.SurfaceConfig;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.t;
import com.huawei.hms.support.log.HMSLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;
import p308t6.l;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements N7.a.InterfaceC0071a, f, l.a, p388y7.a.InterfaceC0503a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34453a;

    public /* synthetic */ a(int i10) {
        this.f34453a = i10;
    }

    private final void c(b bVar) {
    }

    public static int e(int i10, int i11, int i12, int i13) {
        return i10 + i11 + i12 + i13;
    }

    public static A5.b f(Parcel parcel) {
        A5.b bVarM3 = A5.b.a.M3(parcel.readStrongBinder());
        parcel.recycle();
        return bVarM3;
    }

    public static n0 g(n0 n0Var, SurfaceConfig surfaceConfig, ArrayList arrayList, n0 n0Var2) {
        n0Var.a(surfaceConfig);
        arrayList.add(n0Var2);
        return new n0();
    }

    public static String h(String str, String str2, StringBuilder sb2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String i(Locale locale, String str, String str2, Locale locale2, String str3) {
        Intrinsics.checkNotNullExpressionValue(locale, str);
        String lowerCase = str2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, str3);
        return lowerCase;
    }

    public static String j(Object[] objArr, int i10, Locale locale, String str, String str2) {
        String str3 = String.format(locale, str, Arrays.copyOf(objArr, i10));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static void k(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.getMessage());
        HMSLog.e(str, sb2.toString());
    }

    public static void l(String str, String str2, StringBuilder sb2) {
        sb2.append(str);
        Log.d(str2, sb2.toString());
    }

    @Override // N7.a.InterfaceC0071a
    public void a(b bVar) {
        switch (this.f34453a) {
            case 2:
                break;
            default:
                ((X7.a) bVar.get()).a();
                p293s7.f.f35828b.b("Registering RemoteConfig Rollouts subscriber", null);
                break;
        }
    }

    @Override // Ic.f
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.f34453a) {
            case 4:
                p282rc.b bVar = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Conversion error: ", th.getMessage()));
                break;
            case 5:
                p282rc.b bVar2 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Recommendation Results View error: ", th.getMessage()));
                break;
            case 6:
                p282rc.b bVar3 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Search Submit error: ", th.getMessage()));
                break;
            default:
                p282rc.b bVar4 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Browse Result Click error: ", th.getMessage()));
                break;
        }
    }

    @Override // p388y7.a.InterfaceC0503a
    public Object b(JsonReader jsonReader) throws IOException {
        switch (this.f34453a) {
            case 15:
                d dVar = p388y7.a.f37852a;
                com.google.firebase.crashlytics.internal.model.d.b bVar = new com.google.firebase.crashlytics.internal.model.d.b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    switch (strNextName) {
                        case "libraryName":
                            String strNextString = jsonReader.nextString();
                            if (strNextString == null) {
                                throw new NullPointerException("Null libraryName");
                            }
                            bVar.f21858b = strNextString;
                            break;
                            break;
                        case "arch":
                            String strNextString2 = jsonReader.nextString();
                            if (strNextString2 == null) {
                                throw new NullPointerException("Null arch");
                            }
                            bVar.f21857a = strNextString2;
                            break;
                            break;
                        case "buildId":
                            String strNextString3 = jsonReader.nextString();
                            if (strNextString3 == null) {
                                throw new NullPointerException("Null buildId");
                            }
                            bVar.f21859c = strNextString3;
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
                d dVar2 = p388y7.a.f37852a;
                t.b bVar2 = new t.b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "frames":
                            List<CrashlyticsReport.f.d.a.b.e.AbstractC0262b> listD = p388y7.a.d(jsonReader, new h(17));
                            if (listD == null) {
                                throw new NullPointerException("Null frames");
                            }
                            bVar2.f22012c = listD;
                            break;
                            break;
                        case "name":
                            String strNextString4 = jsonReader.nextString();
                            if (strNextString4 == null) {
                                throw new NullPointerException("Null name");
                            }
                            bVar2.f22010a = strNextString4;
                            break;
                            break;
                        case "importance":
                            bVar2.f22011b = jsonReader.nextInt();
                            bVar2.f22013d = (byte) (bVar2.f22013d | 1);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                return bVar2.a();
        }
    }

    @Override // t6.l.a
    public void d(ValueAnimator valueAnimator, View view) {
        switch (this.f34453a) {
            case 9:
                view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
