package c6;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import u3.g0;
import y3.n2;

/* loaded from: classes.dex */
class f extends a {

    /* renamed from: m, reason: collision with root package name */
    private final String f5786m;

    public f(int i10, String str, b bVar) {
        super(i10, bVar);
        this.f5786m = str;
    }

    @Override // c6.a
    public Intent a() {
        Intent a10 = super.a();
        if (b6.a.a() && this.f5778c != b.Audio) {
            try {
                File c10 = n2.c(g0.f34456a.i(), this.f5778c.d(), this.f5778c.b());
                if (!c10.exists()) {
                    g0.f34465j.c(String.format("File could not be created: %s", c10.getAbsolutePath()));
                    return a10;
                }
                Uri d10 = o2.a.d(g0.f34456a.i(), c10);
                a10.addFlags(1);
                a10.addFlags(2);
                a10.setClipData(ClipData.newRawUri(null, d10));
                a10.putExtra("output", d10);
                return a10;
            } catch (IOException e10) {
                g0.f34465j.c(String.format("Error when attempting to take media: %s", e10.getMessage()));
            }
        }
        return a10;
    }

    @Override // c6.a
    public String d() {
        return this.f5786m;
    }
}
