package e3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class r implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    private static final Set f27187b = x3.v.g("GeneXus.Address", "GeneXus.Component", "GeneXus.Email", "GeneXus.Geolocation", "GeneXus.Html", "GeneXus.Phone", "GeneXus.Url");

    /* renamed from: c, reason: collision with root package name */
    private static final x3.l f27188c;

    /* renamed from: d, reason: collision with root package name */
    private static final x3.l f27189d;

    /* renamed from: a, reason: collision with root package name */
    private String f27190a;

    static {
        x3.l lVar = new x3.l();
        f27188c = lVar;
        lVar.put("GeneXus.Component", "WebView");
        lVar.put("GeneXus.Email", "EmailTextBox");
        lVar.put("GeneXus.Geolocation", "LocationControl");
        lVar.put("GeneXus.Html", "WebView");
        lVar.put("GeneXus.Phone", "PhoneNumericTextBox");
        x3.l lVar2 = new x3.l();
        f27189d = lVar2;
        lVar2.put("GeneXus.Address", "LocateAddress");
        lVar2.put("GeneXus.Email", "SendEmail");
        lVar2.put("GeneXus.Geolocation", "LocateGeoLocation");
        lVar2.put("GeneXus.Phone", "CallNumber");
        lVar2.put("GeneXus.Url", "ViewUrl");
    }

    public r(String str) {
        String i10 = x3.v.i(str);
        i10 = i10.equalsIgnoreCase("int") ? "numeric" : i10;
        i10 = i10.equalsIgnoreCase("char") ? "string" : i10;
        i10 = i10.equalsIgnoreCase("vchar") ? "string" : i10;
        String str2 = i10.equalsIgnoreCase("svchar") ? "string" : i10;
        str2 = str2.equalsIgnoreCase("boolean") ? "bool" : str2;
        if (f27187b.contains("GeneXus." + str2)) {
            str2 = "GeneXus." + str2;
        }
        this.f27190a = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List a() {
        String str;
        ArrayList arrayList = new ArrayList();
        if (x3.v.d(this.f27190a) && (str = (String) f27189d.get(this.f27190a)) != null) {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String b() {
        if (!x3.v.d(this.f27190a)) {
            return null;
        }
        String str = (String) f27188c.get(this.f27190a);
        return str != null ? str : this.f27190a.equalsIgnoreCase("numeric") ? "NumericTextBox" : this.f27190a.equalsIgnoreCase("video") ? "VideoView" : this.f27190a.equalsIgnoreCase("audio") ? "AudioView" : (this.f27190a.equalsIgnoreCase("date") || this.f27190a.equalsIgnoreCase("dtime") || this.f27190a.equalsIgnoreCase("time") || this.f27190a.equalsIgnoreCase("datetime")) ? "DateBox" : f3.c.g(this.f27190a) ? "PhotoEditor" : "TextBox";
    }

    public String c() {
        return this.f27190a;
    }
}
