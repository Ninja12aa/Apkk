package A0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import y0.AbstractC1527v;

/* renamed from: A0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0003b extends AbstractC0004c {

    /* renamed from: e, reason: collision with root package name */
    public final AssetManager f13e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f14f;

    /* renamed from: t, reason: collision with root package name */
    public InputStream f15t;

    /* renamed from: u, reason: collision with root package name */
    public long f16u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f17v;

    public C0003b(Context context) {
        super(false);
        this.f13e = context.getAssets();
    }

    @Override // A0.h
    public final void close() {
        this.f14f = null;
        try {
            try {
                InputStream inputStream = this.f15t;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e9) {
                throw new C0002a(e9, 2000);
            }
        } finally {
            this.f15t = null;
            if (this.f17v) {
                this.f17v = false;
                c();
            }
        }
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        long j9 = this.f16u;
        if (j9 != 0) {
            if (j9 != -1) {
                try {
                    i10 = (int) Math.min(j9, i10);
                } catch (IOException e9) {
                    throw new C0002a(e9, 2000);
                }
            }
            InputStream inputStream = this.f15t;
            String str = AbstractC1527v.f17731a;
            int read = inputStream.read(bArr, i9, i10);
            if (read != -1) {
                long j10 = this.f16u;
                if (j10 != -1) {
                    this.f16u = j10 - read;
                }
                b(read);
                return read;
            }
        }
        return -1;
    }

    @Override // A0.h
    public final Uri s() {
        return this.f14f;
    }

    @Override // A0.h
    public final long z(k kVar) {
        try {
            Uri uri = kVar.f40a;
            long j9 = kVar.f44e;
            this.f14f = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            e();
            InputStream open = this.f13e.open(path, 1);
            this.f15t = open;
            if (open.skip(j9) < j9) {
                throw new C0002a(null, 2008);
            }
            long j10 = kVar.f45f;
            if (j10 != -1) {
                this.f16u = j10;
            } else {
                long available = this.f15t.available();
                this.f16u = available;
                if (available == 2147483647L) {
                    this.f16u = -1L;
                }
            }
            this.f17v = true;
            h(kVar);
            return this.f16u;
        } catch (C0002a e9) {
            throw e9;
        } catch (IOException e10) {
            throw new C0002a(e10, e10 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }
}
