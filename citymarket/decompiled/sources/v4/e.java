package v4;

import android.net.Uri;
import e3.a0;
import e3.d0;
import e3.o0;
import h2.w0;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import u3.g0;
import y3.n0;

/* loaded from: classes.dex */
class e implements s3.b {
    e() {
    }

    private static void l(d0 d0Var) {
        if (d0Var != null && d0Var.h0() == f3.b.Online) {
            throw new IllegalStateException(String.format("Object %s only supports ONLINE but is being called via LocalApplicationServer.", d0Var.getName()));
        }
    }

    @Override // s3.b
    public c3.c a(String str) {
        l(g0.f34456a.getDefinition().n(str));
        return new i(str);
    }

    @Override // s3.b
    public x3.r b(File file, String str, n0 n0Var) {
        File file2 = new File(w0.u().s() + h2.r.a("binary", FilenameUtils.getExtension(file.getPath())));
        FileUtils.copyFile(file, file2);
        return x3.r.h(Uri.fromFile(file2).toString());
    }

    @Override // s3.b
    public c3.b c(String str) {
        a0 n10 = g0.f34456a.getDefinition().n(str);
        l(n10);
        return (n10 == null || !(n10 instanceof o0)) ? (n10 == null || !(n10 instanceof e3.k)) ? new c(str) : new g(str) : new i(str);
    }

    @Override // s3.b
    public List d(String str, Map map) {
        return j.f(str, map);
    }

    @Override // s3.b
    public List e(String str, Map map) {
        return j.a(str, map);
    }

    @Override // s3.b
    public s3.c f(s3.a aVar, int i10, int i11, int i12, Date date) {
        l(aVar.d().getParent());
        if (g0.f34465j.s(2) >= 3) {
            g0.f34465j.q(2, "Genexus-DB", "Query: " + aVar.f() + "?" + aVar.i());
        }
        return new h(aVar.d()).b(aVar, i10, i11, i12);
    }

    @Override // s3.b
    public c3.b g(String str, String str2) {
        a0 n10 = g0.f34456a.getDefinition().n(str2);
        l(n10);
        return (n10 == null || !(n10 instanceof o0)) ? c(str2) : new i(str, str2);
    }

    @Override // s3.b
    public boolean h() {
        return false;
    }

    @Override // s3.b
    public d3.m i(String str, Map map) {
        return j.c(str, map);
    }

    @Override // s3.b
    public List j(String str, Map map) {
        return j.b(str, map);
    }

    @Override // s3.b
    public c3.a k(String str) {
        l(g0.f34456a.getDefinition().f(str));
        return new f(str);
    }
}
