package A0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class e extends AbstractC0004c {

    /* renamed from: e, reason: collision with root package name */
    public final ContentResolver f22e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f23f;

    /* renamed from: t, reason: collision with root package name */
    public AssetFileDescriptor f24t;

    /* renamed from: u, reason: collision with root package name */
    public FileInputStream f25u;

    /* renamed from: v, reason: collision with root package name */
    public long f26v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f27w;

    public e(Context context) {
        super(false);
        this.f22e = context.getContentResolver();
    }

    @Override // A0.h
    public final void close() {
        this.f23f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f25u;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f25u = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f24t;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e9) {
                        throw new C0005d(e9, 2000);
                    }
                } finally {
                    this.f24t = null;
                    if (this.f27w) {
                        this.f27w = false;
                        c();
                    }
                }
            } catch (IOException e10) {
                throw new C0005d(e10, 2000);
            }
        } catch (Throwable th) {
            this.f25u = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f24t;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f24t = null;
                    if (this.f27w) {
                        this.f27w = false;
                        c();
                    }
                    throw th;
                } catch (IOException e11) {
                    throw new C0005d(e11, 2000);
                }
            } finally {
                this.f24t = null;
                if (this.f27w) {
                    this.f27w = false;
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
        long j9 = this.f26v;
        if (j9 != 0) {
            if (j9 != -1) {
                try {
                    i10 = (int) Math.min(j9, i10);
                } catch (IOException e9) {
                    throw new C0005d(e9, 2000);
                }
            }
            FileInputStream fileInputStream = this.f25u;
            String str = AbstractC1527v.f17731a;
            int read = fileInputStream.read(bArr, i9, i10);
            if (read != -1) {
                long j10 = this.f26v;
                if (j10 != -1) {
                    this.f26v = j10 - read;
                }
                b(read);
                return read;
            }
        }
        return -1;
    }

    @Override // A0.h
    public final Uri s() {
        return this.f23f;
    }

    @Override // A0.h
    public final long z(k kVar) {
        int i9;
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            try {
                Uri normalizeScheme = kVar.f40a.normalizeScheme();
                this.f23f = normalizeScheme;
                e();
                boolean equals = Objects.equals(normalizeScheme.getScheme(), "content");
                ContentResolver contentResolver = this.f22e;
                if (equals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
                } else {
                    openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(normalizeScheme, "r");
                }
                this.f24t = openAssetFileDescriptor;
                if (openAssetFileDescriptor == null) {
                    i9 = 2000;
                    try {
                        throw new C0005d(new IOException("Could not open file descriptor for: " + normalizeScheme), 2000);
                    } catch (IOException e9) {
                        e = e9;
                        if (e instanceof FileNotFoundException) {
                            i9 = 2005;
                        }
                        throw new C0005d(e, i9);
                    }
                }
                long length = openAssetFileDescriptor.getLength();
                FileInputStream fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
                this.f25u = fileInputStream;
                long j9 = kVar.f44e;
                if (length != -1 && j9 > length) {
                    throw new C0005d(null, 2008);
                }
                long startOffset = openAssetFileDescriptor.getStartOffset();
                long skip = fileInputStream.skip(startOffset + j9) - startOffset;
                if (skip != j9) {
                    throw new C0005d(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f26v = -1L;
                    } else {
                        long position = size - channel.position();
                        this.f26v = position;
                        if (position < 0) {
                            throw new C0005d(null, 2008);
                        }
                    }
                } else {
                    long j10 = length - skip;
                    this.f26v = j10;
                    if (j10 < 0) {
                        throw new C0005d(null, 2008);
                    }
                }
                long j11 = kVar.f45f;
                if (j11 != -1) {
                    long j12 = this.f26v;
                    this.f26v = j12 == -1 ? j11 : Math.min(j12, j11);
                }
                this.f27w = true;
                h(kVar);
                return j11 != -1 ? j11 : this.f26v;
            } catch (IOException e10) {
                e = e10;
                i9 = 2000;
            }
        } catch (C0005d e11) {
            throw e11;
        }
    }
}
