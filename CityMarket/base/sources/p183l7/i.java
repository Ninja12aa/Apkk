package p183l7;

import I7.d;
import Ic.a;
import O.n0;
import V.b;
import W7.f;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Base64;
import android.util.JsonReader;
import android.view.View;
import androidx.camera.core.InterfaceC1427n;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.g;
import com.google.firebase.crashlytics.internal.model.q;
import java.io.IOException;
import java.util.ArrayList;
import p174kotlin.jvm.internal.Intrinsics;
import p308t6.l;
import p316te.C3304t;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements f.a, Ic.f, a, l.a, p301t.a, b, p388y7.a.InterfaceC0503a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33083a;

    public /* synthetic */ i(int i10) {
        this.f33083a = i10;
    }

    public static int a(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    public static int e(int i10, String str) {
        return String.valueOf(str).length() + i10;
    }

    public static n0 f(ArrayList arrayList, n0 n0Var) {
        arrayList.add(n0Var);
        return new n0();
    }

    public static String g(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(str);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, str2);
        return string;
    }

    public static String h(String str, int i10, String str2) {
        return str + i10 + str2;
    }

    public static String i(StringBuilder sb2, String str) {
        return str + ((Object) sb2);
    }

    public static String j(StringBuilder sb2, boolean z10, char c10) {
        sb2.append(z10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static void k(String str, C3304t c3304t) {
        c3304t.S(new InterfaceC1427n.a(str));
    }

    @Override // Ic.f
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.f33083a) {
            case 3:
                p282rc.b bVar = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Purchase error: ", th.getMessage()));
                break;
            case 4:
                p282rc.b bVar2 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Browse Results Loaded error: ", th.getMessage()));
                break;
            case 5:
                p282rc.b bVar3 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Browse Result Click error: ", th.getMessage()));
                break;
            case 6:
            default:
                p282rc.b bVar4 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Recommendation Result Click error: ", th.getMessage()));
                break;
            case 7:
                p282rc.b bVar5 = p282rc.b.f35679a;
                Ac.a.c(p282rc.b.f35679a, B.l.k("Autocomplete Select error: ", th.getMessage()));
                break;
        }
    }

    @Override // p301t.a
    public Object apply(Object obj) {
        return null;
    }

    @Override // p388y7.a.InterfaceC0503a
    public Object b(JsonReader jsonReader) throws IOException {
        switch (this.f33083a) {
            case 18:
                d dVar = p388y7.a.f37852a;
                g.b bVar = new g.b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    strNextName.getClass();
                    if (strNextName.equals("filename")) {
                        String strNextString = jsonReader.nextString();
                        if (strNextString == null) {
                            throw new NullPointerException("Null filename");
                        }
                        bVar.f21870a = strNextString;
                    } else if (strNextName.equals("contents")) {
                        byte[] bArrDecode = Base64.decode(jsonReader.nextString(), 2);
                        if (bArrDecode == null) {
                            throw new NullPointerException("Null contents");
                        }
                        bVar.f21871b = bArrDecode;
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                return bVar.a();
            default:
                d dVar2 = p388y7.a.f37852a;
                q.b bVar2 = new q.b();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    strNextName2.getClass();
                    switch (strNextName2) {
                        case "name":
                            String strNextString2 = jsonReader.nextString();
                            if (strNextString2 == null) {
                                throw new NullPointerException("Null name");
                            }
                            bVar2.f21986c = strNextString2;
                            break;
                            break;
                        case "size":
                            bVar2.f21985b = jsonReader.nextLong();
                            bVar2.f21988e = (byte) (bVar2.f21988e | 2);
                            break;
                        case "uuid":
                            bVar2.f21987d = new String(Base64.decode(jsonReader.nextString(), 2), CrashlyticsReport.f21655a);
                            break;
                        case "baseAddress":
                            bVar2.f21984a = jsonReader.nextLong();
                            bVar2.f21988e = (byte) (bVar2.f21988e | 1);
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

    @Override // W7.f.a
    public String c(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : "";
    }

    @Override // t6.l.a
    public void d(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // Ic.a
    public void run() {
        p282rc.b bVar = p282rc.b.f35679a;
    }
}
