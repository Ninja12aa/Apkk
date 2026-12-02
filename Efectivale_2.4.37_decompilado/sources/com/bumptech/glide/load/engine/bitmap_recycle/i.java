package com.bumptech.glide.load.engine.bitmap_recycle;

import a1.k;
import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i implements LruPoolStrategy {

    /* renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f6158d;

    /* renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f6159e;

    /* renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f6160f;

    /* renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f6161g;

    /* renamed from: h, reason: collision with root package name */
    private static final Bitmap.Config[] f6162h;

    /* renamed from: a, reason: collision with root package name */
    private final c f6163a = new c();

    /* renamed from: b, reason: collision with root package name */
    private final d f6164b = new d();

    /* renamed from: c, reason: collision with root package name */
    private final Map f6165c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6166a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f6166a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6166a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6166a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6166a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements Poolable {

        /* renamed from: a, reason: collision with root package name */
        private final c f6167a;

        /* renamed from: b, reason: collision with root package name */
        int f6168b;

        /* renamed from: c, reason: collision with root package name */
        private Bitmap.Config f6169c;

        public b(c cVar) {
            this.f6167a = cVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.Poolable
        public void a() {
            this.f6167a.c(this);
        }

        public void b(int i6, Bitmap.Config config) {
            this.f6168b = i6;
            this.f6169c = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f6168b == bVar.f6168b && k.d(this.f6169c, bVar.f6169c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i6;
            int i7 = this.f6168b * 31;
            Bitmap.Config config = this.f6169c;
            if (config != null) {
                i6 = config.hashCode();
            } else {
                i6 = 0;
            }
            return i7 + i6;
        }

        public String toString() {
            return i.h(this.f6168b, this.f6169c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends com.bumptech.glide.load.engine.bitmap_recycle.a {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i6, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.b(i6, config);
            return bVar;
        }
    }

    static {
        Bitmap.Config config;
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            int length = configArr.length - 1;
            config = Bitmap.Config.RGBA_F16;
            configArr[length] = config;
        }
        f6158d = configArr;
        f6159e = configArr;
        f6160f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f6161g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f6162h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap j6 = j(bitmap.getConfig());
        Integer num2 = (Integer) j6.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                j6.remove(num);
                return;
            } else {
                j6.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    private b g(int i6, Bitmap.Config config) {
        b e6 = this.f6163a.e(i6, config);
        Bitmap.Config[] i7 = i(config);
        int length = i7.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                break;
            }
            Bitmap.Config config2 = i7[i8];
            Integer num = (Integer) j(config2).ceilingKey(Integer.valueOf(i6));
            if (num != null && num.intValue() <= i6 * 8) {
                if (num.intValue() != i6 || (config2 != null ? !config2.equals(config) : config != null)) {
                    this.f6163a.c(e6);
                    return this.f6163a.e(num.intValue(), config2);
                }
            } else {
                i8++;
            }
        }
        return e6;
    }

    static String h(int i6, Bitmap.Config config) {
        return "[" + i6 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        Bitmap.Config config2;
        if (Build.VERSION.SDK_INT >= 26) {
            config2 = Bitmap.Config.RGBA_F16;
            if (config2.equals(config)) {
                return f6159e;
            }
        }
        int i6 = a.f6166a[config.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return new Bitmap.Config[]{config};
                    }
                    return f6162h;
                }
                return f6161g;
            }
            return f6160f;
        }
        return f6158d;
    }

    private NavigableMap j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f6165c.get(config);
        if (navigableMap == null) {
            TreeMap treeMap = new TreeMap();
            this.f6165c.put(config, treeMap);
            return treeMap;
        }
        return navigableMap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String a(int i6, int i7, Bitmap.Config config) {
        return h(k.g(i6, i7, config), config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public int b(Bitmap bitmap) {
        return k.h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public void c(Bitmap bitmap) {
        b e6 = this.f6163a.e(k.h(bitmap), bitmap.getConfig());
        this.f6164b.d(e6, bitmap);
        NavigableMap j6 = j(bitmap.getConfig());
        Integer num = (Integer) j6.get(Integer.valueOf(e6.f6168b));
        Integer valueOf = Integer.valueOf(e6.f6168b);
        int i6 = 1;
        if (num != null) {
            i6 = 1 + num.intValue();
        }
        j6.put(valueOf, Integer.valueOf(i6));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap d(int i6, int i7, Bitmap.Config config) {
        b g6 = g(k.g(i6, i7, config), config);
        Bitmap bitmap = (Bitmap) this.f6164b.a(g6);
        if (bitmap != null) {
            f(Integer.valueOf(g6.f6168b), bitmap);
            bitmap.reconfigure(i6, i7, config);
        }
        return bitmap;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public String e(Bitmap bitmap) {
        return h(k.h(bitmap), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.LruPoolStrategy
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f6164b.f();
        if (bitmap != null) {
            f(Integer.valueOf(k.h(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f6164b);
        sb.append(", sortedSizes=(");
        for (Map.Entry entry : this.f6165c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f6165c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
