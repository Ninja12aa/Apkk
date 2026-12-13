package A0;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import u7.AbstractC1330t;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class s extends AbstractC0004c {

    /* renamed from: e, reason: collision with root package name */
    public RandomAccessFile f83e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f84f;

    /* renamed from: t, reason: collision with root package name */
    public long f85t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f86u;

    @Override // A0.h
    public final void close() {
        this.f84f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f83e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e9) {
                throw new r(e9, 2000);
            }
        } finally {
            this.f83e = null;
            if (this.f86u) {
                this.f86u = false;
                c();
            }
        }
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        long j9 = this.f85t;
        if (j9 == 0) {
            return -1;
        }
        try {
            RandomAccessFile randomAccessFile = this.f83e;
            String str = AbstractC1527v.f17731a;
            int read = randomAccessFile.read(bArr, i9, (int) Math.min(j9, i10));
            if (read > 0) {
                this.f85t -= read;
                b(read);
            }
            return read;
        } catch (IOException e9) {
            throw new r(e9, 2000);
        }
    }

    @Override // A0.h
    public final Uri s() {
        return this.f84f;
    }

    @Override // A0.h
    public final long z(k kVar) {
        Uri uri = kVar.f40a;
        long j9 = kVar.f44e;
        this.f84f = uri;
        e();
        try {
            String path = uri.getPath();
            path.getClass();
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.f83e = randomAccessFile;
            try {
                randomAccessFile.seek(j9);
                long j10 = kVar.f45f;
                if (j10 == -1) {
                    j10 = this.f83e.length() - j9;
                }
                this.f85t = j10;
                if (j10 < 0) {
                    throw new r(null, null, 2008);
                }
                this.f86u = true;
                h(kVar);
                return this.f85t;
            } catch (IOException e9) {
                throw new r(e9, 2000);
            }
        } catch (FileNotFoundException e10) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new r(e10, ((e10.getCause() instanceof ErrnoException) && ((ErrnoException) e10.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            String path2 = uri.getPath();
            String query = uri.getQuery();
            String fragment = uri.getFragment();
            StringBuilder f9 = AbstractC1330t.f("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=", path2, ",query=", query, ",fragment=");
            f9.append(fragment);
            throw new r(f9.toString(), e10, 1004);
        } catch (SecurityException e11) {
            throw new r(e11, 2006);
        } catch (RuntimeException e12) {
            throw new r(e12, 2000);
        }
    }
}
