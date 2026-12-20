package p051d3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.UUID;
import p156jd.c;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26438a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f26440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26441d;

    public /* synthetic */ d(String str, String str2, p180l4.d dVar) {
        this.f26439b = str;
        this.f26440c = str2;
        this.f26441d = dVar;
    }

    public /* synthetic */ d(I i10, e eVar, String str) {
        this.f26440c = i10;
        this.f26441d = eVar;
        this.f26439b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() throws IOException {
        T path;
        Object obj = this.f26441d;
        Serializable serializable = this.f26440c;
        String str = this.f26439b;
        switch (this.f26438a) {
            case 0:
                File cacheDir = ((e) obj).f26443a.getCacheDir();
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                File file = new File(cacheDir, string);
                file.createNewFile();
                InputStream inputStreamB = e.b(str);
                if (inputStreamB != null) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file, false);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = inputStreamB.read(bArr);
                                if (i10 != -1) {
                                    fileOutputStream.write(bArr, 0, i10);
                                } else {
                                    Unit unit = Unit.f31176a;
                                    c.a(fileOutputStream, null);
                                    path = file.toURI().toURL().getPath();
                                }
                                try {
                                    throw th;
                                } catch (Throwable th) {
                                    c.a(inputStreamB, th);
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                c.a(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                path = 0;
                c.a(inputStreamB, null);
                ((I) serializable).f31220a = path;
                return Unit.f31176a;
            default:
                Pair pair = new Pair("messageId", str);
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = ((String) serializable).toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return ((p180l4.d) obj).f33040c.c("inbox:tag:remove", p174kotlin.collections.I.h(pair, new Pair("tag", lowerCase)));
        }
    }
}
