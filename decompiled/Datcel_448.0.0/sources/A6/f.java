package A6;

import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.AbstractC0404o;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import l0.AbstractActivityC0918A;
import org.apache.tika.Tika;
import org.apache.tika.detect.Detector;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MimeTypes;
import q.f1;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class f implements p, V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public W6.b f140a;

    /* renamed from: b, reason: collision with root package name */
    public c f141b;

    /* renamed from: c, reason: collision with root package name */
    public Application f142c;

    /* renamed from: d, reason: collision with root package name */
    public V6.a f143d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC0404o f144e;

    /* renamed from: f, reason: collision with root package name */
    public d f145f;

    /* renamed from: t, reason: collision with root package name */
    public AbstractActivityC0918A f146t;

    /* renamed from: u, reason: collision with root package name */
    public r f147u;

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        this.f140a = binding;
        V6.a aVar = this.f143d;
        if (aVar != null) {
            Z6.f fVar = aVar.f7108c;
            kotlin.jvm.internal.k.e(fVar, "getBinaryMessenger(...)");
            Context context = aVar.f7106a;
            kotlin.jvm.internal.k.d(context, "null cannot be cast to non-null type android.app.Application");
            W6.b bVar = this.f140a;
            kotlin.jvm.internal.k.c(bVar);
            AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) bVar).f15288a;
            kotlin.jvm.internal.k.e(abstractActivityC0918A, "getActivity(...)");
            W6.b bVar2 = this.f140a;
            kotlin.jvm.internal.k.c(bVar2);
            this.f146t = abstractActivityC0918A;
            this.f142c = (Application) context;
            this.f141b = new c(abstractActivityC0918A);
            r rVar = new r(fVar, "miguelruivo.flutter.plugins.filepicker");
            this.f147u = rVar;
            rVar.b(this);
            c cVar = this.f141b;
            if (cVar != null) {
                new Z6.j(fVar, "miguelruivo.flutter.plugins.filepickerevent").a(new e(cVar, 0));
                this.f145f = new d(abstractActivityC0918A);
                f1 f1Var = (f1) bVar2;
                f1Var.a(cVar);
                AbstractC0404o lifecycle = ((HiddenLifecycleReference) f1Var.f15289b).getLifecycle();
                this.f144e = lifecycle;
                d dVar = this.f145f;
                if (dVar == null || lifecycle == null) {
                    return;
                }
                lifecycle.a(dVar);
            }
        }
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        this.f143d = binding;
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        W6.b bVar;
        c cVar = this.f141b;
        if (cVar != null && (bVar = this.f140a) != null) {
            ((f1) bVar).i(cVar);
        }
        this.f140a = null;
        d dVar = this.f145f;
        if (dVar != null) {
            AbstractC0404o abstractC0404o = this.f144e;
            if (abstractC0404o != null) {
                abstractC0404o.b(dVar);
            }
            Application application = this.f142c;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(dVar);
            }
        }
        this.f144e = null;
        c cVar2 = this.f141b;
        if (cVar2 != null) {
            cVar2.f135u = null;
        }
        this.f141b = null;
        r rVar = this.f147u;
        if (rVar != null) {
            rVar.b(null);
        }
        this.f147u = null;
        this.f142c = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        this.f143d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016b A[Catch: all -> 0x0172, TryCatch #0 {all -> 0x0172, blocks: (B:74:0x0134, B:76:0x013b, B:79:0x0142, B:80:0x0161, B:83:0x016e, B:85:0x016b, B:86:0x015d), top: B:73:0x0134 }] */
    @Override // Z6.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(o call, q qVar) {
        String detect;
        Context applicationContext;
        boolean z8 = false;
        kotlin.jvm.internal.k.f(call, "call");
        if (this.f146t == null) {
            ((Y6.i) qVar).a(null, "no_activity", "file picker plugin requires a foreground activity");
            return;
        }
        n nVar = new n((Y6.i) qVar, 0);
        Object obj = call.f8215b;
        HashMap hashMap = obj instanceof HashMap ? (HashMap) obj : null;
        String str = call.f8214a;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1349088399) {
                if (hashCode != 3522941) {
                    if (hashCode == 94746189 && str.equals("clear")) {
                        AbstractActivityC0918A abstractActivityC0918A = this.f146t;
                        if (abstractActivityC0918A != null && (applicationContext = abstractActivityC0918A.getApplicationContext()) != null) {
                            try {
                                j.h(new File(applicationContext.getCacheDir() + "/file_picker/"));
                                z8 = true;
                            } catch (Exception e9) {
                                Log.e("FilePickerUtils", "There was an error while clearing cached files: " + e9);
                            }
                            r3 = Boolean.valueOf(z8);
                        }
                        nVar.c(r3);
                        return;
                    }
                } else if (str.equals("save")) {
                    Object obj2 = hashMap != null ? hashMap.get("fileType") : null;
                    kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                    String c3 = j.c((String) obj2);
                    String str2 = (String) (hashMap != null ? hashMap.get("initialDirectory") : null);
                    byte[] bArr = (byte[]) (hashMap != null ? hashMap.get("bytes") : null);
                    String valueOf = String.valueOf(hashMap != null ? hashMap.get("fileName") : null);
                    if (valueOf.length() > 0 && !P7.h.E(valueOf, ".")) {
                        String detect2 = new Tika().detect(bArr);
                        kotlin.jvm.internal.k.c(detect2);
                        valueOf = AbstractC1330t.d(valueOf, ".", P7.h.P(detect2, "/", detect2));
                    }
                    c cVar = this.f141b;
                    if (cVar != null) {
                        if (cVar.f129b != null) {
                            int i9 = c.f126w;
                            nVar.a(null, "already_active", "File picker is already active");
                            return;
                        }
                        cVar.f129b = nVar;
                        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
                        intent.addCategory("android.intent.category.OPENABLE");
                        if (valueOf != null && valueOf.length() != 0) {
                            intent.putExtra("android.intent.extra.TITLE", valueOf);
                        }
                        cVar.f136v = bArr;
                        if (!"dir".equals(c3)) {
                            try {
                                Tika tika = new Tika();
                                if (valueOf != null && valueOf.length() != 0) {
                                    Detector detector = tika.getDetector();
                                    TikaInputStream tikaInputStream = TikaInputStream.get(bArr);
                                    Metadata metadata = new Metadata();
                                    metadata.set(TikaCoreProperties.RESOURCE_NAME_KEY, valueOf);
                                    detect = detector.detect(tikaInputStream, metadata).toString();
                                    if (kotlin.jvm.internal.k.a(detect, MimeTypes.PLAIN_TEXT)) {
                                        kotlin.jvm.internal.k.c(detect);
                                    } else {
                                        detect = "*/*";
                                    }
                                    intent.setType(detect);
                                }
                                detect = tika.detect(bArr);
                                if (kotlin.jvm.internal.k.a(detect, MimeTypes.PLAIN_TEXT)) {
                                }
                                intent.setType(detect);
                            } catch (Throwable th) {
                                intent.setType("*/*");
                                Log.e("FilePickerDelegate", "Failed to detect mime type. " + th);
                            }
                        }
                        if (str2 != null && str2.length() != 0 && Build.VERSION.SDK_INT >= 26) {
                            intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str2));
                        }
                        AbstractActivityC0918A abstractActivityC0918A2 = cVar.f128a;
                        if (intent.resolveActivity(abstractActivityC0918A2.getPackageManager()) != null) {
                            abstractActivityC0918A2.startActivityForResult(intent, c.f127x);
                            return;
                        } else {
                            Log.e("FilePickerDelegate", "Can't find a valid activity to handle the request. Make sure you've a file explorer installed.");
                            cVar.b("invalid_format_type", "Can't handle the provided file type.");
                            return;
                        }
                    }
                    return;
                }
            } else if (str.equals("custom")) {
                ArrayList g2 = j.g((ArrayList) (hashMap != null ? hashMap.get("allowedExtensions") : null));
                c cVar2 = this.f141b;
                if (cVar2 != null) {
                    j.i(cVar2, j.c(str), (Boolean) (hashMap != null ? hashMap.get("allowMultipleSelection") : null), (Boolean) (hashMap != null ? hashMap.get("withData") : null), g2, (Integer) (hashMap != null ? hashMap.get("compressionQuality") : null), nVar);
                    return;
                }
                return;
            }
        }
        kotlin.jvm.internal.k.c(str);
        String c9 = j.c(str);
        if (c9 == null) {
            nVar.b();
            return;
        }
        c cVar3 = this.f141b;
        if (cVar3 != null) {
            j.i(cVar3, c9, (Boolean) (hashMap != null ? hashMap.get("allowMultipleSelection") : null), (Boolean) (hashMap != null ? hashMap.get("withData") : null), j.g((ArrayList) (hashMap != null ? hashMap.get("allowedExtensions") : null)), (Integer) (hashMap != null ? hashMap.get("compressionQuality") : null), nVar);
        }
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        kotlin.jvm.internal.k.f(binding, "binding");
        onAttachedToActivity(binding);
    }
}
