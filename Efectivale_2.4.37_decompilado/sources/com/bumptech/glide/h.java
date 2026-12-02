package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.b;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.h;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.DirectResourceLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.b;
import com.bumptech.glide.load.model.e;
import com.bumptech.glide.load.model.j;
import com.bumptech.glide.load.model.l;
import com.bumptech.glide.load.model.m;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.b0;
import com.bumptech.glide.load.resource.bitmap.d0;
import com.bumptech.glide.load.resource.bitmap.e0;
import com.bumptech.glide.load.resource.bitmap.f0;
import com.bumptech.glide.load.resource.bitmap.t;
import com.bumptech.glide.load.resource.bitmap.z;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.util.GlideSuppliers;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import q0.a;
import q0.b;
import q0.c;
import q0.d;
import q0.e;
import s0.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements GlideSuppliers.GlideSupplier {

        /* renamed from: a, reason: collision with root package name */
        private boolean f5943a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Glide f5944b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f5945c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.bumptech.glide.module.a f5946d;

        a(Glide glide, List list, com.bumptech.glide.module.a aVar) {
            this.f5944b = glide;
            this.f5945c = list;
            this.f5946d = aVar;
        }

        @Override // com.bumptech.glide.util.GlideSuppliers.GlideSupplier
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public g get() {
            if (!this.f5943a) {
                i0.a.a("Glide registry");
                this.f5943a = true;
                try {
                    return h.a(this.f5944b, this.f5945c, this.f5946d);
                } finally {
                    this.f5943a = false;
                    i0.a.b();
                }
            }
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
    }

    static g a(Glide glide, List list, com.bumptech.glide.module.a aVar) {
        BitmapPool f6 = glide.f();
        ArrayPool e6 = glide.e();
        Context applicationContext = glide.i().getApplicationContext();
        GlideExperiments g6 = glide.i().g();
        g gVar = new g();
        b(applicationContext, gVar, f6, e6, g6);
        c(applicationContext, glide, gVar, list, aVar);
        return gVar;
    }

    private static void b(Context context, g gVar, BitmapPool bitmapPool, ArrayPool arrayPool, GlideExperiments glideExperiments) {
        ResourceDecoder hVar;
        ResourceDecoder e0Var;
        String str;
        g gVar2;
        gVar.o(new DefaultImageHeaderParser());
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 27) {
            gVar.o(new t());
        }
        Resources resources = context.getResources();
        List g6 = gVar.g();
        com.bumptech.glide.load.resource.gif.a aVar = new com.bumptech.glide.load.resource.gif.a(context, g6, bitmapPool, arrayPool);
        ResourceDecoder m6 = VideoDecoder.m(bitmapPool);
        Downsampler downsampler = new Downsampler(gVar.g(), resources.getDisplayMetrics(), bitmapPool, arrayPool);
        if (i6 >= 28 && glideExperiments.a(b.C0074b.class)) {
            e0Var = new z();
            hVar = new com.bumptech.glide.load.resource.bitmap.i();
        } else {
            hVar = new com.bumptech.glide.load.resource.bitmap.h(downsampler);
            e0Var = new e0(downsampler, arrayPool);
        }
        if (i6 >= 28) {
            gVar.e("Animation", InputStream.class, Drawable.class, t0.c.f(g6, arrayPool));
            gVar.e("Animation", ByteBuffer.class, Drawable.class, t0.c.a(g6, arrayPool));
        }
        t0.g gVar3 = new t0.g(context);
        com.bumptech.glide.load.resource.bitmap.c cVar = new com.bumptech.glide.load.resource.bitmap.c(arrayPool);
        v0.a aVar2 = new v0.a();
        v0.d dVar = new v0.d();
        ContentResolver contentResolver = context.getContentResolver();
        gVar.a(ByteBuffer.class, new com.bumptech.glide.load.model.a()).a(InputStream.class, new l(arrayPool)).e("Bitmap", ByteBuffer.class, Bitmap.class, hVar).e("Bitmap", InputStream.class, Bitmap.class, e0Var);
        if (ParcelFileDescriptorRewinder.c()) {
            str = "Animation";
            gVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new b0(downsampler));
        } else {
            str = "Animation";
        }
        gVar.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.c(bitmapPool));
        String str2 = str;
        gVar.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, m6).d(Bitmap.class, Bitmap.class, n.a.a()).e("Bitmap", Bitmap.class, Bitmap.class, new f0()).b(Bitmap.class, cVar).e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, hVar)).e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, e0Var)).e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, m6)).b(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(bitmapPool, cVar)).e(str2, InputStream.class, com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.i(g6, aVar, arrayPool)).e(str2, ByteBuffer.class, com.bumptech.glide.load.resource.gif.c.class, aVar).b(com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.d()).d(GifDecoder.class, GifDecoder.class, n.a.a()).e("Bitmap", GifDecoder.class, Bitmap.class, new com.bumptech.glide.load.resource.gif.g(bitmapPool)).c(Uri.class, Drawable.class, gVar3).c(Uri.class, Bitmap.class, new d0(gVar3, bitmapPool)).p(new a.C0167a()).d(File.class, ByteBuffer.class, new b.C0079b()).d(File.class, InputStream.class, new FileLoader.d()).c(File.class, File.class, new u0.a()).d(File.class, ParcelFileDescriptor.class, new FileLoader.b()).d(File.class, File.class, n.a.a()).p(new h.a(arrayPool));
        if (ParcelFileDescriptorRewinder.c()) {
            gVar2 = gVar;
            gVar2.p(new ParcelFileDescriptorRewinder.a());
        } else {
            gVar2 = gVar;
        }
        ModelLoaderFactory g7 = DirectResourceLoader.g(context);
        ModelLoaderFactory c7 = DirectResourceLoader.c(context);
        ModelLoaderFactory e6 = DirectResourceLoader.e(context);
        Class cls = Integer.TYPE;
        gVar2.d(cls, InputStream.class, g7).d(Integer.class, InputStream.class, g7).d(cls, AssetFileDescriptor.class, c7).d(Integer.class, AssetFileDescriptor.class, c7).d(cls, Drawable.class, e6).d(Integer.class, Drawable.class, e6).d(Uri.class, InputStream.class, com.bumptech.glide.load.model.k.f(context)).d(Uri.class, AssetFileDescriptor.class, com.bumptech.glide.load.model.k.e(context));
        j.c cVar2 = new j.c(resources);
        j.a aVar3 = new j.a(resources);
        j.b bVar = new j.b(resources);
        gVar2.d(Integer.class, Uri.class, cVar2).d(cls, Uri.class, cVar2).d(Integer.class, AssetFileDescriptor.class, aVar3).d(cls, AssetFileDescriptor.class, aVar3).d(Integer.class, InputStream.class, bVar).d(cls, InputStream.class, bVar);
        gVar2.d(String.class, InputStream.class, new DataUrlLoader.b()).d(Uri.class, InputStream.class, new DataUrlLoader.b()).d(String.class, InputStream.class, new m.c()).d(String.class, ParcelFileDescriptor.class, new m.b()).d(String.class, AssetFileDescriptor.class, new m.a()).d(Uri.class, InputStream.class, new AssetUriLoader.b(context.getAssets())).d(Uri.class, AssetFileDescriptor.class, new AssetUriLoader.a(context.getAssets())).d(Uri.class, InputStream.class, new b.a(context)).d(Uri.class, InputStream.class, new c.a(context));
        if (i6 >= 29) {
            gVar2.d(Uri.class, InputStream.class, new d.c(context));
            gVar2.d(Uri.class, ParcelFileDescriptor.class, new d.b(context));
        }
        boolean a7 = glideExperiments.a(b.e.class);
        gVar2.d(Uri.class, InputStream.class, new UriLoader.c(contentResolver, a7)).d(Uri.class, ParcelFileDescriptor.class, new UriLoader.b(contentResolver, a7)).d(Uri.class, AssetFileDescriptor.class, new UriLoader.a(contentResolver, a7)).d(Uri.class, InputStream.class, new o.a()).d(URL.class, InputStream.class, new e.a()).d(Uri.class, File.class, new e.a(context)).d(com.bumptech.glide.load.model.c.class, InputStream.class, new a.C0163a()).d(byte[].class, ByteBuffer.class, new ByteArrayLoader.a()).d(byte[].class, InputStream.class, new ByteArrayLoader.c()).d(Uri.class, Uri.class, n.a.a()).d(Drawable.class, Drawable.class, n.a.a()).c(Drawable.class, Drawable.class, new t0.h()).q(Bitmap.class, BitmapDrawable.class, new v0.b(resources)).q(Bitmap.class, byte[].class, aVar2).q(Drawable.class, byte[].class, new v0.c(bitmapPool, aVar2, dVar)).q(com.bumptech.glide.load.resource.gif.c.class, byte[].class, dVar);
        ResourceDecoder d6 = VideoDecoder.d(bitmapPool);
        gVar2.c(ByteBuffer.class, Bitmap.class, d6);
        gVar2.c(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, d6));
    }

    private static void c(Context context, Glide glide, g gVar, List list, com.bumptech.glide.module.a aVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GlideModule glideModule = (GlideModule) it.next();
            try {
                glideModule.b(context, glide, gVar);
            } catch (AbstractMethodError e6) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + glideModule.getClass().getName(), e6);
            }
        }
        if (aVar != null) {
            aVar.b(context, glide, gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GlideSuppliers.GlideSupplier d(Glide glide, List list, com.bumptech.glide.module.a aVar) {
        return new a(glide, list, aVar);
    }
}
