package w8;

import F6.e;
import G7.c;
import V6.b;
import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import org.apache.tika.mime.MimeTypes;
import x7.C1499h;

/* loaded from: classes.dex */
public final class a implements b, p {

    /* renamed from: a, reason: collision with root package name */
    public r f17336a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f17337b;

    /* renamed from: c, reason: collision with root package name */
    public final C1499h f17338c = AbstractC1032b.D(new e(this, 3));

    public final File a() {
        WeakReference weakReference = this.f17337b;
        if (weakReference == null) {
            k.k("weakReference");
            throw null;
        }
        Object obj = weakReference.get();
        k.c(obj);
        return new File(((Context) obj).getCacheDir(), "share_whatsapp");
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        r rVar = new r(flutterPluginBinding.f7108c, "share_whatsapp");
        this.f17336a = rVar;
        rVar.b(this);
        this.f17337b = new WeakReference(flutterPluginBinding.f7106a);
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f17336a;
        if (rVar == null) {
            k.k("channel");
            throw null;
        }
        rVar.b(null);
        WeakReference weakReference = this.f17337b;
        if (weakReference != null) {
            weakReference.clear();
        } else {
            k.k("weakReference");
            throw null;
        }
    }

    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        int i9;
        boolean z8;
        k.f(call, "call");
        StringBuilder sb = new StringBuilder("method=");
        String str = call.f8214a;
        sb.append(str);
        sb.append(", argument=");
        Object obj = call.f8215b;
        sb.append(obj);
        Log.d("SHARE_WHATSAPP", sb.toString());
        int i10 = 0;
        if (k.a(str, "installed")) {
            try {
                k.d(obj, "null cannot be cast to non-null type kotlin.String");
                String str2 = (String) obj;
                WeakReference weakReference = this.f17337b;
                if (weakReference == null) {
                    k.k("weakReference");
                    throw null;
                }
                Context context = (Context) weakReference.get();
                if (context == null) {
                    ((i) qVar).a(null, "INVALID_CONTEXT", "No application context found");
                    return;
                }
                PackageManager packageManager = context.getPackageManager();
                k.e(packageManager, "getPackageManager(...)");
                try {
                    packageManager.getPackageInfo(str2, 0);
                    i10 = 1;
                } catch (PackageManager.NameNotFoundException unused) {
                }
                ((i) qVar).c(Integer.valueOf(i10));
                return;
            } catch (Exception e9) {
                ((i) qVar).a(e9, "ERROR_INSTALLED", e9.getMessage());
                return;
            }
        }
        if (!k.a(str, "share")) {
            ((i) qVar).b();
            return;
        }
        File a2 = a();
        File[] listFiles = a2.listFiles();
        if (a2.exists() && listFiles != null && listFiles.length != 0) {
            for (File file : listFiles) {
                file.delete();
            }
            a2.delete();
        }
        String str3 = "*/*";
        try {
            String str4 = (String) call.a("packageName");
            String str5 = (String) call.a("phone");
            String str6 = (String) call.a("text");
            String str7 = (String) call.a("contentType");
            String str8 = (String) call.a("file");
            WeakReference weakReference2 = this.f17337b;
            if (weakReference2 == null) {
                k.k("weakReference");
                throw null;
            }
            Context context2 = (Context) weakReference2.get();
            if (context2 == null) {
                ((i) qVar).a(null, "INVALID_CONTEXT", "No application context found");
                return;
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setPackage(str4);
            if (str5 != null) {
                intent.putExtra("jid", str5.concat("@s.whatsapp.net"));
            }
            if (str6 != null) {
                intent.putExtra("android.intent.extra.TEXT", str6);
            }
            intent.setType("*/*");
            if (str8 != null) {
                if (str7 != null) {
                    str3 = str7;
                }
                intent.setType(str3);
                File file2 = new File(str8);
                try {
                    String canonicalPath = file2.getCanonicalPath();
                    k.c(canonicalPath);
                    String canonicalPath2 = a().getCanonicalPath();
                    k.e(canonicalPath2, "getCanonicalPath(...)");
                    z8 = P7.p.D(canonicalPath, canonicalPath2);
                } catch (IOException unused2) {
                    z8 = false;
                }
                if (z8) {
                    throw new IOException("Shared file can not be located in '" + a().getCanonicalPath() + '\'');
                }
                File a4 = a();
                if (!a4.exists()) {
                    a4.mkdirs();
                }
                File file3 = new File(a4, file2.getName());
                c.x(file2, file3);
                Log.d("SHARE_WHATSAPP", "Cache file path : " + file3.getCanonicalPath());
                intent.putExtra("android.intent.extra.STREAM", FileProvider.d(context2, (String) this.f17338c.getValue(), file3));
            } else if (str6 != null) {
                intent.setType(MimeTypes.PLAIN_TEXT);
            }
            Intent createChooser = Intent.createChooser(intent, null);
            createChooser.addFlags(67108864);
            createChooser.addFlags(268435456);
            if (str8 != null) {
                i9 = 1;
                createChooser.addFlags(1);
            } else {
                i9 = 1;
            }
            context2.startActivity(createChooser);
            ((i) qVar).c(Integer.valueOf(i9));
        } catch (Exception e10) {
            ((i) qVar).a(e10, "ERROR_SHARE", e10.getMessage());
        }
    }
}
