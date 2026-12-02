package androidx.customview.widget;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class FocusStrategy {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface BoundsAdapter<T> {
        void a(Object obj, Rect rect);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface CollectionAdapter<T, V> {
        Object a(Object obj, int i6);

        int b(Object obj);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements Comparator {

        /* renamed from: b, reason: collision with root package name */
        private final Rect f3138b = new Rect();

        /* renamed from: e, reason: collision with root package name */
        private final Rect f3139e = new Rect();

        /* renamed from: f, reason: collision with root package name */
        private final boolean f3140f;

        /* renamed from: g, reason: collision with root package name */
        private final BoundsAdapter f3141g;

        a(boolean z6, BoundsAdapter boundsAdapter) {
            this.f3140f = z6;
            this.f3141g = boundsAdapter;
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            Rect rect = this.f3138b;
            Rect rect2 = this.f3139e;
            this.f3141g.a(obj, rect);
            this.f3141g.a(obj2, rect2);
            int i6 = rect.top;
            int i7 = rect2.top;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            int i8 = rect.left;
            int i9 = rect2.left;
            if (i8 < i9) {
                if (!this.f3140f) {
                    return -1;
                }
                return 1;
            }
            if (i8 > i9) {
                if (this.f3140f) {
                    return -1;
                }
                return 1;
            }
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if (i10 < i11) {
                return -1;
            }
            if (i10 > i11) {
                return 1;
            }
            int i12 = rect.right;
            int i13 = rect2.right;
            if (i12 < i13) {
                if (!this.f3140f) {
                    return -1;
                }
                return 1;
            }
            if (i12 > i13) {
                if (this.f3140f) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    private static boolean a(int i6, Rect rect, Rect rect2, Rect rect3) {
        boolean b7 = b(i6, rect, rect2);
        if (b(i6, rect, rect3) || !b7) {
            return false;
        }
        if (j(i6, rect, rect3) && i6 != 17 && i6 != 66 && k(i6, rect, rect2) >= m(i6, rect, rect3)) {
            return false;
        }
        return true;
    }

    private static boolean b(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            if (rect2.right < rect.left || rect2.left > rect.right) {
                return false;
            }
            return true;
        }
        if (rect2.bottom < rect.top || rect2.top > rect.bottom) {
            return false;
        }
        return true;
    }

    public static Object c(Object obj, CollectionAdapter collectionAdapter, BoundsAdapter boundsAdapter, Object obj2, Rect rect, int i6) {
        Rect rect2 = new Rect(rect);
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        rect2.offset(0, -(rect.height() + 1));
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    rect2.offset(-(rect.width() + 1), 0);
                }
            } else {
                rect2.offset(0, rect.height() + 1);
            }
        } else {
            rect2.offset(rect.width() + 1, 0);
        }
        int b7 = collectionAdapter.b(obj);
        Rect rect3 = new Rect();
        Object obj3 = null;
        for (int i7 = 0; i7 < b7; i7++) {
            Object a7 = collectionAdapter.a(obj, i7);
            if (a7 != obj2) {
                boundsAdapter.a(a7, rect3);
                if (h(i6, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    obj3 = a7;
                }
            }
        }
        return obj3;
    }

    public static Object d(Object obj, CollectionAdapter collectionAdapter, BoundsAdapter boundsAdapter, Object obj2, int i6, boolean z6, boolean z7) {
        int b7 = collectionAdapter.b(obj);
        ArrayList arrayList = new ArrayList(b7);
        for (int i7 = 0; i7 < b7; i7++) {
            arrayList.add(collectionAdapter.a(obj, i7));
        }
        Collections.sort(arrayList, new a(z6, boundsAdapter));
        if (i6 != 1) {
            if (i6 == 2) {
                return e(obj2, arrayList, z7);
            }
            throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
        }
        return f(obj2, arrayList, z7);
    }

    private static Object e(Object obj, ArrayList arrayList, boolean z6) {
        int lastIndexOf;
        int size = arrayList.size();
        if (obj == null) {
            lastIndexOf = -1;
        } else {
            lastIndexOf = arrayList.lastIndexOf(obj);
        }
        int i6 = lastIndexOf + 1;
        if (i6 < size) {
            return arrayList.get(i6);
        }
        if (z6 && size > 0) {
            return arrayList.get(0);
        }
        return null;
    }

    private static Object f(Object obj, ArrayList arrayList, boolean z6) {
        int indexOf;
        int size = arrayList.size();
        if (obj == null) {
            indexOf = size;
        } else {
            indexOf = arrayList.indexOf(obj);
        }
        int i6 = indexOf - 1;
        if (i6 >= 0) {
            return arrayList.get(i6);
        }
        if (z6 && size > 0) {
            return arrayList.get(size - 1);
        }
        return null;
    }

    private static int g(int i6, int i7) {
        return (i6 * 13 * i6) + (i7 * i7);
    }

    private static boolean h(int i6, Rect rect, Rect rect2, Rect rect3) {
        if (!i(rect, rect2, i6)) {
            return false;
        }
        if (!i(rect, rect3, i6) || a(i6, rect, rect2, rect3)) {
            return true;
        }
        if (a(i6, rect, rect3, rect2) || g(k(i6, rect, rect2), o(i6, rect, rect2)) >= g(k(i6, rect, rect3), o(i6, rect, rect3))) {
            return false;
        }
        return true;
    }

    private static boolean i(Rect rect, Rect rect2, int i6) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        int i7 = rect.top;
                        int i8 = rect2.top;
                        if ((i7 >= i8 && rect.bottom > i8) || rect.bottom >= rect2.bottom) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                int i9 = rect.left;
                int i10 = rect2.left;
                if ((i9 >= i10 && rect.right > i10) || rect.right >= rect2.right) {
                    return false;
                }
                return true;
            }
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            if ((i11 <= i12 && rect.top < i12) || rect.top <= rect2.top) {
                return false;
            }
            return true;
        }
        int i13 = rect.right;
        int i14 = rect2.right;
        if ((i13 <= i14 && rect.left < i14) || rect.left <= rect2.left) {
            return false;
        }
        return true;
    }

    private static boolean j(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        if (rect.bottom > rect2.top) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                if (rect.right > rect2.left) {
                    return false;
                }
                return true;
            }
            if (rect.top < rect2.bottom) {
                return false;
            }
            return true;
        }
        if (rect.left < rect2.right) {
            return false;
        }
        return true;
    }

    private static int k(int i6, Rect rect, Rect rect2) {
        return Math.max(0, l(i6, rect, rect2));
    }

    private static int l(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        i7 = rect2.top;
                        i8 = rect.bottom;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    i7 = rect2.left;
                    i8 = rect.right;
                }
            } else {
                i7 = rect.top;
                i8 = rect2.bottom;
            }
        } else {
            i7 = rect.left;
            i8 = rect2.right;
        }
        return i7 - i8;
    }

    private static int m(int i6, Rect rect, Rect rect2) {
        return Math.max(1, n(i6, rect, rect2));
    }

    private static int n(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        i7 = rect2.bottom;
                        i8 = rect.bottom;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    i7 = rect2.right;
                    i8 = rect.right;
                }
            } else {
                i7 = rect.top;
                i8 = rect2.top;
            }
        } else {
            i7 = rect.left;
            i8 = rect2.left;
        }
        return i7 - i8;
    }

    private static int o(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs((rect.left + (rect.width() / 2)) - (rect2.left + (rect2.width() / 2)));
        }
        return Math.abs((rect.top + (rect.height() / 2)) - (rect2.top + (rect2.height() / 2)));
    }
}
