package P4;

import Q4.g;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p145j2.f;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p238p0.C3145b;
import p333v.o;

/* JADX INFO: compiled from: CustomTabsIntentFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011J\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0002\b\u0018J%\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0001¢\u0006\u0002\b\u001cJ%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0001¢\u0006\u0002\b J%\u0010!\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\b$J%\u0010%\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\r2\u0006\u0010\t\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/github/droibit/flutter/plugins/customtabs/core/CustomTabsIntentFactory;", "", "resources", "Lcom/github/droibit/flutter/plugins/customtabs/core/ResourceFactory;", "<init>", "(Lcom/github/droibit/flutter/plugins/customtabs/core/ResourceFactory;)V", "()V", "createIntentOptions", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsIntentOptions;", "options", "", "", "createIntent", "Landroidx/browser/customtabs/CustomTabsIntent;", "context", "Landroid/content/Context;", "sessionProvider", "Lcom/github/droibit/flutter/plugins/customtabs/core/session/CustomTabsSessionProvider;", "applyColorSchemes", "", "builder", "Landroidx/browser/customtabs/CustomTabsIntent$Builder;", "colorSchemes", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsColorSchemes;", "applyColorSchemes$flutter_custom_tabs_android_release", "applyCloseButton", "closeButton", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsCloseButton;", "applyCloseButton$flutter_custom_tabs_android_release", "applyAnimations", "animations", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/CustomTabsAnimations;", "applyAnimations$flutter_custom_tabs_android_release", "applyPartialCustomTabsConfiguration", "configuration", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/PartialCustomTabsConfiguration;", "applyPartialCustomTabsConfiguration$flutter_custom_tabs_android_release", "applyBrowserConfiguration", "customTabsIntent", "Lcom/github/droibit/flutter/plugins/customtabs/core/options/BrowserConfiguration;", "applyBrowserConfiguration$flutter_custom_tabs_android_release", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f5914a;

    public a() {
        this(new e());
    }

    public a(@NotNull e resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f5914a = resources;
    }

    @Nullable
    public static Q4.e b(@Nullable Map map) {
        if (map == null) {
            return null;
        }
        Q4.e.a aVar = new Q4.e.a();
        Q4.d.a aVar2 = new Q4.d.a();
        Map map2 = (Map) map.get("colorSchemes");
        if (map2 != null) {
            Long l9 = (Long) map2.get("colorScheme");
            aVar2.f6147a = l9 != null ? Integer.valueOf((int) l9.longValue()) : null;
            aVar2.f6148b = Q4.d.a.a((Map) map2.get("lightParams"));
            aVar2.f6149c = Q4.d.a.a((Map) map2.get("darkParams"));
            aVar2.f6150d = Q4.d.a.a((Map) map2.get("defaultParams"));
        }
        aVar.f6163a = new Q4.d(aVar2.f6147a, aVar2.f6148b, aVar2.f6149c, aVar2.f6150d);
        aVar.f6164b = (Boolean) map.get("urlBarHidingEnabled");
        Long l10 = (Long) map.get("shareState");
        aVar.f6165c = l10 != null ? Integer.valueOf((int) l10.longValue()) : null;
        aVar.f6166d = (Boolean) map.get("showTitle");
        aVar.f6167e = (Boolean) map.get("instantAppsEnabled");
        aVar.f6168f = (Boolean) map.get("bookmarksButtonEnabled");
        aVar.f6169g = (Boolean) map.get("downloadButtonEnabled");
        aVar.f6170h = (Boolean) map.get("shareIdentityEnabled");
        Q4.c.a aVar3 = new Q4.c.a();
        Map map3 = (Map) map.get("closeButton");
        if (map3 != null) {
            aVar3.f6141a = (String) map3.get("icon");
            Long l11 = (Long) map3.get("position");
            aVar3.f6142b = l11 != null ? Integer.valueOf((int) l11.longValue()) : null;
        }
        aVar.f6171i = new Q4.c(aVar3.f6141a, aVar3.f6142b);
        Q4.b.a aVar4 = new Q4.b.a();
        Map map4 = (Map) map.get("animations");
        if (map4 != null) {
            aVar4.f6135a = (String) map4.get("startEnter");
            aVar4.f6136b = (String) map4.get("startExit");
            aVar4.f6137c = (String) map4.get("endEnter");
            aVar4.f6138d = (String) map4.get("endExit");
        }
        aVar.f6172j = new Q4.b(aVar4.f6135a, aVar4.f6136b, aVar4.f6137c, aVar4.f6138d);
        Q4.a.C0090a c0090a = new Q4.a.C0090a();
        Map map5 = (Map) map.get("browser");
        if (map5 != null) {
            c0090a.f6126a = (Boolean) map5.get("prefersExternalBrowser");
            c0090a.f6127b = (Boolean) map5.get("prefersDefaultBrowser");
            List list = (List) map5.get("fallbackCustomTabs");
            c0090a.f6128c = list != null ? CollectionsKt.l0(list) : null;
            c0090a.f6129d = (Map) map5.get("headers");
            c0090a.f6130e = (String) map5.get("sessionPackageName");
        }
        aVar.f6173k = new Q4.a(c0090a.f6126a, c0090a.f6127b, c0090a.f6128c, c0090a.f6129d, c0090a.f6130e);
        g.a aVar5 = new g.a();
        Map map6 = (Map) map.get("partial");
        if (map6 != null) {
            aVar5.f6187a = (Double) map6.get("initialHeight");
            Long l12 = (Long) map6.get("activityHeightResizeBehavior");
            aVar5.f6188b = l12 != null ? Integer.valueOf((int) l12.longValue()) : null;
            Long l13 = (Long) map6.get("activityHeightResizeBehavior");
            aVar5.f6188b = l13 != null ? Integer.valueOf((int) l13.longValue()) : null;
            aVar5.f6189c = (Double) map6.get("initialWidth");
            aVar5.f6190d = (Double) map6.get("activitySideSheetBreakpoint");
            aVar5.f6191e = (Boolean) map6.get("activitySideSheetMaximizationEnabled");
            Long l14 = (Long) map6.get("activitySideSheetPosition");
            aVar5.f6192f = l14 != null ? Integer.valueOf((int) l14.longValue()) : null;
            Long l15 = (Long) map6.get("activitySideSheetDecorationType");
            aVar5.f6193g = l15 != null ? Integer.valueOf((int) l15.longValue()) : null;
            Long l16 = (Long) map6.get("activitySideSheetRoundedCornersPosition");
            aVar5.f6194h = l16 != null ? Integer.valueOf((int) l16.longValue()) : null;
            aVar5.f6196j = (Boolean) map6.get("backgroundInteractionEnabled");
            Long l17 = (Long) map6.get("cornerRadius");
            aVar5.f6195i = l17 != null ? Integer.valueOf((int) l17.longValue()) : null;
        }
        return new Q4.e(aVar.f6163a, aVar.f6164b, aVar.f6165c, aVar.f6166d, aVar.f6167e, aVar.f6168f, aVar.f6169g, aVar.f6170h, aVar.f6171i, aVar.f6172j, aVar.f6173k, new g(aVar5.f6187a, aVar5.f6188b, aVar5.f6189c, aVar5.f6190d, aVar5.f6191e, aVar5.f6192f, aVar5.f6193g, aVar5.f6194h, aVar5.f6195i, aVar5.f6196j));
    }

    @NotNull
    public final o a(@NotNull Context context, @NotNull Q4.e options, @NotNull R4.c sessionProvider) {
        int identifier;
        int identifier2;
        int identifier3;
        int identifier4;
        Drawable drawableB;
        Parcelable bitmap;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "options";
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(sessionProvider, "sessionProvider");
        Q4.a aVar = options.f6161k;
        if (aVar == null) {
            Q4.a.C0090a c0090a = new Q4.a.C0090a();
            aVar = new Q4.a(c0090a.f6126a, c0090a.f6127b, c0090a.f6128c, c0090a.f6129d, c0090a.f6130e);
        }
        String str2 = aVar.f6125e;
        o.d builder = new o.d(sessionProvider.a(str2));
        Intent intent = builder.f36605a;
        Q4.d colorSchemes = options.f6151a;
        if (colorSchemes != null) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(colorSchemes, "colorSchemes");
            Integer num = colorSchemes.f6143a;
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue < 0 || iIntValue > 2) {
                    throw new IllegalArgumentException("Invalid value for the colorScheme argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", iIntValue);
            }
            p333v.a aVar2 = colorSchemes.f6144b;
            if (aVar2 != null) {
                builder.b(1, aVar2);
            }
            p333v.a aVar3 = colorSchemes.f6145c;
            if (aVar3 != null) {
                builder.b(2, aVar3);
            }
            p333v.a aVar4 = colorSchemes.f6146d;
            if (aVar4 != null) {
                builder.f36609e = aVar4.a();
            }
        }
        Boolean bool = options.f6152b;
        if (bool != null) {
            intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", bool.booleanValue());
        }
        Integer num2 = options.f6153c;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            if (iIntValue2 < 0 || iIntValue2 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            builder.f36610f = iIntValue2;
            if (iIntValue2 == 1) {
                intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
            } else if (iIntValue2 == 2) {
                intent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
            } else {
                intent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            }
        }
        Boolean bool2 = options.f6154d;
        if (bool2 != null) {
            intent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = options.f6155e;
        if (bool3 != null) {
            builder.f36611g = bool3.booleanValue();
        }
        Boolean bool4 = options.f6156f;
        if (bool4 != null) {
            intent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", !bool4.booleanValue());
        }
        Boolean bool5 = options.f6157g;
        if (bool5 != null) {
            intent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", !bool5.booleanValue());
        }
        Boolean bool6 = options.f6158h;
        if (bool6 != null) {
            builder.f36612h = bool6.booleanValue();
        }
        e eVar = this.f5914a;
        Q4.c closeButton = options.f6159i;
        if (closeButton != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(closeButton, "closeButton");
            String str3 = closeButton.f6139a;
            if (str3 != null) {
                eVar.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                Resources resources = context.getResources();
                int identifier5 = e.f5915a.a(str3) ? resources.getIdentifier(str3, null, null) : resources.getIdentifier(str3, "drawable", context.getPackageName());
                if (identifier5 == 0 || (drawableB = p270r0.a.C0448a.b(context, identifier5)) == null) {
                    bitmap = null;
                } else {
                    int intrinsicWidth = drawableB.getIntrinsicWidth();
                    int intrinsicHeight = drawableB.getIntrinsicHeight();
                    if (drawableB instanceof BitmapDrawable) {
                        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawableB;
                        if (bitmapDrawable.getBitmap() == null) {
                            throw new IllegalArgumentException("bitmap is null");
                        }
                        bitmap = (intrinsicWidth == bitmapDrawable.getBitmap().getWidth() && intrinsicHeight == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), intrinsicWidth, intrinsicHeight, true);
                    } else {
                        Rect bounds = drawableB.getBounds();
                        int i10 = bounds.left;
                        int i11 = bounds.top;
                        int i12 = bounds.right;
                        int i13 = bounds.bottom;
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                        drawableB.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                        drawableB.draw(new Canvas(bitmapCreateBitmap));
                        drawableB.setBounds(i10, i11, i12, i13);
                        bitmap = bitmapCreateBitmap;
                    }
                }
                if (bitmap != null) {
                    intent.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", bitmap);
                }
            } else {
                str = "options";
                aVar = aVar;
                str2 = str2;
                eVar = eVar;
            }
            Integer num3 = closeButton.f6140b;
            if (num3 != null) {
                int iIntValue3 = num3.intValue();
                if (iIntValue3 < 0 || iIntValue3 > 2) {
                    throw new IllegalArgumentException("Invalid value for the position argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", iIntValue3);
            }
        } else {
            str = "options";
            aVar = aVar;
            str2 = str2;
            eVar = eVar;
        }
        Q4.b animations = options.f6160j;
        if (animations != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(animations, "animations");
            eVar.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources2 = context.getResources();
            String str4 = animations.f6131a;
            if (str4 == null) {
                identifier = 0;
            } else {
                identifier = e.f5915a.a(str4) ? resources2.getIdentifier(str4, null, null) : resources2.getIdentifier(str4, "anim", context.getPackageName());
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources3 = context.getResources();
            String str5 = animations.f6132b;
            if (str5 == null) {
                identifier2 = 0;
            } else {
                identifier2 = e.f5915a.a(str5) ? resources3.getIdentifier(str5, null, null) : resources3.getIdentifier(str5, "anim", context.getPackageName());
            }
            if (identifier != 0 && identifier2 != 0) {
                builder.f36607c = ActivityOptions.makeCustomAnimation(context, identifier, identifier2);
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources4 = context.getResources();
            String str6 = animations.f6133c;
            if (str6 == null) {
                identifier3 = 0;
            } else {
                identifier3 = e.f5915a.a(str6) ? resources4.getIdentifier(str6, null, null) : resources4.getIdentifier(str6, "anim", context.getPackageName());
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources5 = context.getResources();
            String str7 = animations.f6134d;
            if (str7 == null) {
                identifier4 = 0;
            } else {
                identifier4 = e.f5915a.a(str7) ? resources5.getIdentifier(str7, null, null) : resources5.getIdentifier(str7, "anim", context.getPackageName());
            }
            if (identifier3 != 0 && identifier4 != 0) {
                intent.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", new C3145b.a(ActivityOptions.makeCustomAnimation(context, identifier3, identifier4)).f34236a.toBundle());
            }
        }
        g configuration = options.f6162l;
        if (configuration != null) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            Double d10 = configuration.f6177a;
            if (d10 != null) {
                double dDoubleValue = d10.doubleValue();
                eVar.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                int i14 = (int) ((dDoubleValue * ((double) context.getResources().getDisplayMetrics().density)) + 0.5d);
                Integer num4 = configuration.f6178b;
                if (num4 == null) {
                    builder.c(i14, 0);
                } else {
                    builder.c(i14, num4.intValue());
                }
            }
            Double d11 = configuration.f6179c;
            if (d11 != null) {
                double dDoubleValue2 = d11.doubleValue();
                eVar.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                int i15 = (int) ((dDoubleValue2 * ((double) context.getResources().getDisplayMetrics().density)) + 0.5d);
                if (i15 <= 0) {
                    throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_WIDTH_PX", i15);
            }
            Double d12 = configuration.f6180d;
            if (d12 != null) {
                int iDoubleValue = (int) d12.doubleValue();
                if (iDoubleValue <= 0) {
                    throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_BREAKPOINT_DP", iDoubleValue);
            }
            Boolean bool7 = configuration.f6181e;
            if (bool7 != null) {
                intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_ENABLE_MAXIMIZATION", bool7.booleanValue());
            }
            Integer num5 = configuration.f6182f;
            if (num5 != null) {
                int iIntValue4 = num5.intValue();
                if (iIntValue4 < 0 || iIntValue4 > 2) {
                    throw new IllegalArgumentException("Invalid value for the sideSheetPosition argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_POSITION", iIntValue4);
            }
            Integer num6 = configuration.f6183g;
            if (num6 != null) {
                int iIntValue5 = num6.intValue();
                if (iIntValue5 < 0 || iIntValue5 > 3) {
                    throw new IllegalArgumentException("Invalid value for the decorationType argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_DECORATION_TYPE", iIntValue5);
            }
            Integer num7 = configuration.f6184h;
            if (num7 != null) {
                int iIntValue6 = num7.intValue();
                if (iIntValue6 < 0 || iIntValue6 > 2) {
                    throw new IllegalArgumentException("Invalid value for the roundedCornersPosition./ argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION", iIntValue6);
            }
            Integer num8 = configuration.f6185i;
            if (num8 != null) {
                int iIntValue7 = num8.intValue();
                if (iIntValue7 < 0 || iIntValue7 > 16) {
                    throw new IllegalArgumentException("Invalid value for the cornerRadiusDp argument");
                }
                intent.putExtra("androidx.browser.customtabs.extra.TOOLBAR_CORNER_RADIUS_DP", iIntValue7);
            }
            Boolean bool8 = configuration.f6186j;
            if (bool8 != null) {
                intent.putExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", !bool8.booleanValue());
            }
        }
        o customTabsIntent = builder.a();
        Intrinsics.checkNotNullExpressionValue(customTabsIntent, "build(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customTabsIntent, "customTabsIntent");
        Q4.a aVar5 = aVar;
        Intrinsics.checkNotNullParameter(aVar5, str);
        Intent intent2 = customTabsIntent.f36603a;
        Intrinsics.checkNotNullExpressionValue(intent2, "intent");
        Map<String, String> map = aVar5.f6124d;
        if (map != null) {
            intent2.putExtra("com.android.browser.headers", S4.a.a(map));
        }
        if (intent2.getPackage() == null) {
            if (str2 != null) {
                intent2.setPackage(str2);
            } else {
                Intrinsics.checkNotNullParameter(context, "context");
                Set<String> set = aVar5.f6123c;
                f fVar = set != null ? new f(set) : new f(context);
                if (Intrinsics.a(aVar5.f6122b, Boolean.TRUE)) {
                    Intrinsics.checkNotNullParameter(customTabsIntent, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(customTabsIntent, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    intent2.setPackage(p145j2.a.a(context, false, fVar));
                } else {
                    Intrinsics.checkNotNullParameter(customTabsIntent, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(customTabsIntent, "<this>");
                    Intrinsics.checkNotNullParameter(context, "context");
                    intent2.setPackage(p145j2.a.a(context, true, fVar));
                }
            }
        }
        return customTabsIntent;
    }
}
