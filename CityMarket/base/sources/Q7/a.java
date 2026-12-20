package Q7;

import D7.g;
import T0.f;
import T0.h;
import androidx.annotation.NonNull;
import p183l7.k;

/* JADX INFO: compiled from: IidStore.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f.a<String> f6317c = h.c("|S||P|");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f.a<String> f6318d = h.c("|S|id");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f6319e = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f6320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6321b;

    public a(@NonNull g gVar, String str) {
        this.f6320a = gVar;
        this.f6321b = str;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public a(@NonNull p183l7.f fVar) {
        fVar.a();
        this.f6320a = new g(fVar.f33069a, "com.google.android.gms.appid");
        fVar.a();
        k kVar = fVar.f33071c;
        String str = kVar.f33088e;
        if (str == null) {
            fVar.a();
            str = kVar.f33085b;
            if (str.startsWith("1:") || str.startsWith("2:")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length != 4) {
                    str = null;
                } else {
                    str = strArrSplit[1];
                    if (str.isEmpty()) {
                        str = null;
                    }
                }
            }
        }
        this.f6321b = str;
    }
}
