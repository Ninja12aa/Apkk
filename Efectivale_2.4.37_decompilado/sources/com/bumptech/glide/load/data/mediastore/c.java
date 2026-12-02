package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements DataFetcher {

    /* renamed from: b, reason: collision with root package name */
    private final Uri f6038b;

    /* renamed from: e, reason: collision with root package name */
    private final d f6039e;

    /* renamed from: f, reason: collision with root package name */
    private InputStream f6040f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements ThumbnailQuery {

        /* renamed from: b, reason: collision with root package name */
        private static final String[] f6041b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f6042a;

        a(ContentResolver contentResolver) {
            this.f6042a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.ThumbnailQuery
        public Cursor a(Uri uri) {
            return this.f6042a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f6041b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b implements ThumbnailQuery {

        /* renamed from: b, reason: collision with root package name */
        private static final String[] f6043b = {"_data"};

        /* renamed from: a, reason: collision with root package name */
        private final ContentResolver f6044a;

        b(ContentResolver contentResolver) {
            this.f6044a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.ThumbnailQuery
        public Cursor a(Uri uri) {
            return this.f6044a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f6043b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    c(Uri uri, d dVar) {
        this.f6038b = uri;
        this.f6039e = dVar;
    }

    private static c c(Context context, Uri uri, ThumbnailQuery thumbnailQuery) {
        return new c(uri, new d(Glide.c(context).j().g(), thumbnailQuery, Glide.c(context).e(), context.getContentResolver()));
    }

    public static c f(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() {
        int i6;
        InputStream d6 = this.f6039e.d(this.f6038b);
        if (d6 != null) {
            i6 = this.f6039e.a(this.f6038b);
        } else {
            i6 = -1;
        }
        if (i6 != -1) {
            return new e(d6, i6);
        }
        return d6;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void b() {
        InputStream inputStream = this.f6040f;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public com.bumptech.glide.load.a d() {
        return com.bumptech.glide.load.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
        try {
            InputStream h6 = h();
            this.f6040f = h6;
            dataCallback.f(h6);
        } catch (FileNotFoundException e6) {
            dataCallback.c(e6);
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher
    public void cancel() {
    }
}
