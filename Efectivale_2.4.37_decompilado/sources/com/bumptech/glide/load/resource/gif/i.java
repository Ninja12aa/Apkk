package com.bumptech.glide.load.resource.gif;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i implements ResourceDecoder {

    /* renamed from: a, reason: collision with root package name */
    private final List f6633a;

    /* renamed from: b, reason: collision with root package name */
    private final ResourceDecoder f6634b;

    /* renamed from: c, reason: collision with root package name */
    private final ArrayPool f6635c;

    public i(List list, ResourceDecoder resourceDecoder, ArrayPool arrayPool) {
        this.f6633a = list;
        this.f6634b = resourceDecoder;
        this.f6635c = arrayPool;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Http2.INITIAL_MAX_FRAME_SIZE);
        try {
            byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e6) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e6);
                return null;
            }
            return null;
        }
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Resource b(InputStream inputStream, int i6, int i7, com.bumptech.glide.load.e eVar) {
        byte[] e6 = e(inputStream);
        if (e6 == null) {
            return null;
        }
        return this.f6634b.b(ByteBuffer.wrap(e6), i6, i7, eVar);
    }

    @Override // com.bumptech.glide.load.ResourceDecoder
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, com.bumptech.glide.load.e eVar) {
        if (!((Boolean) eVar.c(h.f6632b)).booleanValue() && ImageHeaderParserUtils.f(this.f6633a, inputStream, this.f6635c) == ImageHeaderParser.ImageType.GIF) {
            return true;
        }
        return false;
    }
}
