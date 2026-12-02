package coil.util;

import androidx.exifinterface.media.ExifInterface;
import coil.ComponentRegistry;
import coil.decode.Decoder;
import coil.fetch.Fetcher;
import coil.map.Mapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;

/* compiled from: ComponentRegistries.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a5\u0010\u0004\u001a\u00020\u0005\"\b\b\u0000\u0010\u0006*\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0002\u0010\u000b\u001a)\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00060\r\"\b\b\u0000\u0010\u0006*\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"mapData", "", "Lcoil/ComponentRegistry;", "data", "requireDecoder", "Lcoil/decode/Decoder;", ExifInterface.GPS_DIRECTION_TRUE, "source", "Lokio/BufferedSource;", "mimeType", "", "(Lcoil/ComponentRegistry;Ljava/lang/Object;Lokio/BufferedSource;Ljava/lang/String;)Lcoil/decode/Decoder;", "requireFetcher", "Lcoil/fetch/Fetcher;", "(Lcoil/ComponentRegistry;Ljava/lang/Object;)Lcoil/fetch/Fetcher;", "coil-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* renamed from: coil.util.-ComponentRegistries, reason: invalid class name */
/* loaded from: classes3.dex */
public final class ComponentRegistries {
    public static final Object mapData(ComponentRegistry componentRegistry, Object data) {
        Intrinsics.checkNotNullParameter(componentRegistry, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        List<Pair<Mapper<? extends Object, ?>, Class<? extends Object>>> mappers$coil_base_release = componentRegistry.getMappers$coil_base_release();
        int size = mappers$coil_base_release.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                Pair<Mapper<? extends Object, ?>, Class<? extends Object>> pair = mappers$coil_base_release.get(i);
                Mapper<? extends Object, ?> component1 = pair.component1();
                if (pair.component2().isAssignableFrom(data.getClass()) && component1.handles(data)) {
                    data = component1.map(data);
                }
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        return data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Fetcher<T> requireFetcher(ComponentRegistry componentRegistry, T data) {
        Pair<Fetcher<? extends Object>, Class<? extends Object>> pair;
        Intrinsics.checkNotNullParameter(componentRegistry, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        List<Pair<Fetcher<? extends Object>, Class<? extends Object>>> fetchers$coil_base_release = componentRegistry.getFetchers$coil_base_release();
        int size = fetchers$coil_base_release.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                pair = fetchers$coil_base_release.get(i);
                Pair<Fetcher<? extends Object>, Class<? extends Object>> pair2 = pair;
                Fetcher<? extends Object> component1 = pair2.component1();
                if (pair2.component2().isAssignableFrom(data.getClass()) && component1.handles(data)) {
                    break;
                }
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        pair = null;
        Pair<Fetcher<? extends Object>, Class<? extends Object>> pair3 = pair;
        if (pair3 == null) {
            throw new IllegalStateException(Intrinsics.stringPlus("Unable to fetch data. No fetcher supports: ", data).toString());
        }
        return (Fetcher) pair3.getFirst();
    }

    public static final <T> Decoder requireDecoder(ComponentRegistry componentRegistry, T data, BufferedSource source, String str) {
        Decoder decoder;
        Intrinsics.checkNotNullParameter(componentRegistry, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(source, "source");
        List<Decoder> decoders$coil_base_release = componentRegistry.getDecoders$coil_base_release();
        int size = decoders$coil_base_release.size() - 1;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                decoder = decoders$coil_base_release.get(i);
                if (decoder.handles(source, str)) {
                    break;
                }
                if (i2 > size) {
                    break;
                }
                i = i2;
            }
        }
        decoder = null;
        Decoder decoder2 = decoder;
        if (decoder2 != null) {
            return decoder2;
        }
        throw new IllegalStateException(Intrinsics.stringPlus("Unable to decode data. No decoder supports: ", data).toString());
    }
}
