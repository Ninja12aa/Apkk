package x9;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import n9.u;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class k extends j {

    static final class a extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f36170b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ArrayList arrayList) {
            super(1);
            this.f36170b = arrayList;
        }

        public final void a(String str) {
            aa.k.f(str, "it");
            this.f36170b.add(str);
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((String) obj);
            return u.f31761a;
        }
    }

    public static final void a(File file, byte[] bArr) {
        aa.k.f(file, "<this>");
        aa.k.f(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bArr);
            u uVar = u.f31761a;
            c.a(fileOutputStream, null);
        } finally {
        }
    }

    public static void b(File file, String str, Charset charset) {
        aa.k.f(file, "<this>");
        aa.k.f(str, "text");
        aa.k.f(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        aa.k.e(bytes, "this as java.lang.String).getBytes(charset)");
        a(file, bytes);
    }

    public static /* synthetic */ void c(File file, String str, Charset charset, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charset = ha.d.f28723b;
        }
        b(file, str, charset);
    }

    public static final void d(File file, Charset charset, z9.l lVar) {
        aa.k.f(file, "<this>");
        aa.k.f(charset, "charset");
        aa.k.f(lVar, "action");
        p.c(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), lVar);
    }

    public static List e(File file, Charset charset) {
        aa.k.f(file, "<this>");
        aa.k.f(charset, "charset");
        ArrayList arrayList = new ArrayList();
        d(file, charset, new a(arrayList));
        return arrayList;
    }

    public static /* synthetic */ List f(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = ha.d.f28723b;
        }
        return e(file, charset);
    }

    public static String g(File file, Charset charset) {
        aa.k.f(file, "<this>");
        aa.k.f(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String f10 = p.f(inputStreamReader);
            c.a(inputStreamReader, null);
            return f10;
        } finally {
        }
    }

    public static /* synthetic */ String h(File file, Charset charset, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charset = ha.d.f28723b;
        }
        return g(file, charset);
    }

    public static void i(File file, byte[] bArr) {
        aa.k.f(file, "<this>");
        aa.k.f(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            u uVar = u.f31761a;
            c.a(fileOutputStream, null);
        } finally {
        }
    }

    public static void j(File file, String str, Charset charset) {
        aa.k.f(file, "<this>");
        aa.k.f(str, "text");
        aa.k.f(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        aa.k.e(bytes, "this as java.lang.String).getBytes(charset)");
        i(file, bytes);
    }

    public static /* synthetic */ void k(File file, String str, Charset charset, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            charset = ha.d.f28723b;
        }
        j(file, str, charset);
    }
}
