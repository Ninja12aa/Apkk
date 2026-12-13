package A0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;
import org.apache.tika.metadata.TikaCoreProperties;
import u7.AbstractC1330t;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class z extends AbstractC0004c {

    /* renamed from: e, reason: collision with root package name */
    public final Context f91e;

    /* renamed from: f, reason: collision with root package name */
    public k f92f;

    /* renamed from: t, reason: collision with root package name */
    public AssetFileDescriptor f93t;

    /* renamed from: u, reason: collision with root package name */
    public FileInputStream f94u;

    /* renamed from: v, reason: collision with root package name */
    public long f95v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f96w;

    public z(Context context) {
        super(false);
        this.f91e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i9) {
        return Uri.parse("rawresource:///" + i9);
    }

    @Override // A0.h
    public final void close() {
        this.f92f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f94u;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f94u = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f93t;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e9) {
                        throw new y(null, e9, 2000);
                    }
                } finally {
                    this.f93t = null;
                    if (this.f96w) {
                        this.f96w = false;
                        c();
                    }
                }
            } catch (IOException e10) {
                throw new y(null, e10, 2000);
            }
        } catch (Throwable th) {
            this.f94u = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f93t;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f93t = null;
                    if (this.f96w) {
                        this.f96w = false;
                        c();
                    }
                    throw th;
                } catch (IOException e11) {
                    throw new y(null, e11, 2000);
                }
            } finally {
                this.f93t = null;
                if (this.f96w) {
                    this.f96w = false;
                    c();
                }
            }
        }
    }

    @Override // v0.InterfaceC1365h
    public final int read(byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            return 0;
        }
        long j9 = this.f95v;
        if (j9 != 0) {
            if (j9 != -1) {
                try {
                    i10 = (int) Math.min(j9, i10);
                } catch (IOException e9) {
                    throw new y(null, e9, 2000);
                }
            }
            FileInputStream fileInputStream = this.f94u;
            String str = AbstractC1527v.f17731a;
            int read = fileInputStream.read(bArr, i9, i10);
            if (read != -1) {
                long j10 = this.f95v;
                if (j10 != -1) {
                    this.f95v = j10 - read;
                }
                b(read);
                return read;
            }
            if (this.f95v != -1) {
                throw new y("End of stream reached having not read sufficient data.", new EOFException(), 2000);
            }
        }
        return -1;
    }

    @Override // A0.h
    public final Uri s() {
        k kVar = this.f92f;
        if (kVar != null) {
            return kVar.f40a;
        }
        return null;
    }

    @Override // A0.h
    public final long z(k kVar) {
        Resources resourcesForApplication;
        int parseInt;
        int i9;
        Resources resources;
        this.f92f = kVar;
        e();
        Uri normalizeScheme = kVar.f40a.normalizeScheme();
        boolean equals = TextUtils.equals("rawresource", normalizeScheme.getScheme());
        Context context = this.f91e;
        if (equals) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new y("rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null, 2000);
            }
            try {
                i9 = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new y("Resource identifier must be an integer.", null, 1004);
            }
        } else {
            if (!TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
                throw new y("Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String path = normalizeScheme.getPath();
            path.getClass();
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e9) {
                    throw new y("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e9, 2005);
                }
            }
            if (path.matches("\\d+")) {
                try {
                    parseInt = Integer.parseInt(path);
                } catch (NumberFormatException unused2) {
                    throw new y("Resource identifier must be an integer.", null, 1004);
                }
            } else {
                parseInt = resourcesForApplication.getIdentifier(AbstractC1330t.d(packageName, TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, path), "raw", null);
                if (parseInt == 0) {
                    throw new y("Resource not found.", null, 2005);
                }
            }
            i9 = parseInt;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i9);
            if (openRawResourceFd == null) {
                throw new y("Resource is compressed: " + normalizeScheme, null, 2000);
            }
            this.f93t = openRawResourceFd;
            long length = openRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(this.f93t.getFileDescriptor());
            this.f94u = fileInputStream;
            long j9 = kVar.f44e;
            try {
                if (length != -1 && j9 > length) {
                    throw new y(null, null, 2008);
                }
                long startOffset = this.f93t.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j9) - startOffset;
                if (skip != j9) {
                    throw new y(null, null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    if (channel.size() == 0) {
                        this.f95v = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f95v = size;
                        if (size < 0) {
                            throw new y(null, null, 2008);
                        }
                    }
                } else {
                    long j10 = length - skip;
                    this.f95v = j10;
                    if (j10 < 0) {
                        throw new i(2008);
                    }
                }
                long j11 = kVar.f45f;
                if (j11 != -1) {
                    long j12 = this.f95v;
                    this.f95v = j12 == -1 ? j11 : Math.min(j12, j11);
                }
                this.f96w = true;
                h(kVar);
                return j11 != -1 ? j11 : this.f95v;
            } catch (y e10) {
                throw e10;
            } catch (IOException e11) {
                throw new y(null, e11, 2000);
            }
        } catch (Resources.NotFoundException e12) {
            throw new y(null, e12, 2005);
        }
    }
}
