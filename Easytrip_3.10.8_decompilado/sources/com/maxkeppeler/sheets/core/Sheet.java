package com.maxkeppeler.sheets.core;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import coil.Coil;
import coil.ImageLoader;
import coil.request.ImageRequest;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.maxkeppeler.sheets.R;
import com.maxkeppeler.sheets.core.utils.AnimationExtKt;
import com.maxkeppeler.sheets.core.utils.DisplayExtKt;
import com.maxkeppeler.sheets.core.utils.ThemeExtKt;
import com.maxkeppeler.sheets.core.views.SheetButtonContainer;
import com.maxkeppeler.sheets.core.views.SheetsDivider;
import com.maxkeppeler.sheets.core.views.SheetsHandle;
import com.maxkeppeler.sheets.core.views.SheetsIcon;
import com.maxkeppeler.sheets.core.views.SheetsTitle;
import com.maxkeppeler.sheets.databinding.SheetsBaseBinding;
import com.maxkeppeler.sheets.databinding.SheetsViewButtonsBinding;
import com.maxkeppeler.sheets.databinding.SheetsViewTopBinding;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Sheet.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u0000 \u008e\u00012\u00020\u0001:\u0002\u008e\u0001B\u0005¢\u0006\u0002\u0010\u0002J%\u0010F\u001a\u00020\u00062\u001b\u0010G\u001a\u0017\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\b\bH\u0007J \u0010H\u001a\u00020\u00062\u0016\u0010/\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`0H\u0007J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u000fJ\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010J\u001a\u00020\u0006H\u0016J\u001a\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u00020 2\b\b\u0002\u0010M\u001a\u00020 H\u0004J\u0010\u0010N\u001a\u00020\u00062\u0006\u0010L\u001a\u00020 H\u0004J\u0010\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020 J\u0010\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020 J\u000e\u0010#\u001a\u00020\u00062\u0006\u0010#\u001a\u00020 J\u000e\u0010$\u001a\u00020\u00062\u0006\u0010$\u001a\u00020 J\u0010\u0010%\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020 J\u0010\u0010O\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u0017H\u0002J\u0010\u0010Q\u001a\u00020\u00062\u0006\u0010L\u001a\u00020 H\u0004J\u0015\u0010R\u001a\u0004\u0018\u0001HS\"\u0004\b\u0000\u0010SH\u0007¢\u0006\u0002\u0010TJ\b\u0010U\u001a\u00020DH\u0007J\u0010\u0010V\u001a\u00020\u00062\u0006\u0010M\u001a\u00020 H\u0002J\b\u0010W\u001a\u00020 H\u0002J\u000e\u0010*\u001a\u00020\u00062\u0006\u0010*\u001a\u00020+J\u0010\u0010X\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020ZH\u0016J\u0018\u0010X\u001a\u00020\u00062\u0010\u0010\u000b\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`\rJ\u0018\u0010[\u001a\u00020\u00062\u0010\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`\u0011J\b\u0010\\\u001a\u00020]H&J&\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010_\u001a\u00020`2\b\u0010a\u001a\u0004\u0018\u00010b2\b\u0010c\u001a\u0004\u0018\u00010dH\u0016J\u0018\u0010e\u001a\u00020\u00062\u0010\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`\u001eJ\u0018\u0010f\u001a\u00020\u00062\u0010\u0010,\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`-J(\u0010f\u001a\u00020\u00062\b\b\u0001\u0010g\u001a\u00020\u00172\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`-J2\u0010f\u001a\u00020\u00062\b\b\u0001\u0010g\u001a\u00020\u00172\b\b\u0001\u0010h\u001a\u00020\u00172\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`-J&\u0010f\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001a2\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`-J0\u0010f\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001a2\b\b\u0001\u0010h\u001a\u00020\u00172\u0016\b\u0002\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`-J\u001a\u0010i\u001a\u00020\u00062\u0006\u0010j\u001a\u00020]2\b\u0010k\u001a\u0004\u0018\u00010dH\u0016J\u000e\u00106\u001a\u00020\u00062\u0006\u00106\u001a\u00020+J%\u0010l\u001a\u00020\u00062\u001b\u0010G\u001a\u0017\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\b\bH\u0007J \u0010m\u001a\u00020\u00062\u0016\u0010n\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`0H\u0007J\u001a\u0010o\u001a\u00020\u00062\u0010\u0010p\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`qH\u0004J\u0010\u0010r\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u001a\u0010s\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u00172\b\b\u0001\u0010t\u001a\u00020\u0017H\u0002J\u001a\u0010u\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u00172\b\u0010v\u001a\u0004\u0018\u00010wH\u0002J\u001a\u0010u\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u00172\b\b\u0001\u0010h\u001a\u00020\u0017H\u0002J\"\u0010x\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u00172\u0010\u0010p\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`qH\u0002J\u0012\u0010y\u001a\u00020\u00062\b\b\u0001\u0010h\u001a\u00020\u0017H\u0004J\u001a\u0010z\u001a\u00020\u00062\u0010\u0010p\u001a\f\u0012\u0004\u0012\u00020\u00060\fj\u0002`qH\u0004J\b\u0010{\u001a\u00020\u0006H\u0002J\b\u0010|\u001a\u00020\u0006H\u0002J\u001a\u0010}\u001a\u00020\u00062\u0006\u0010~\u001a\u00020\u007f2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0007J\t\u0010\u0082\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u0083\u0001\u001a\u00020\u0006H\u0002J\t\u0010\u0084\u0001\u001a\u00020\u0006H\u0002J\u0011\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010M\u001a\u00020 H\u0002J\u0012\u0010\u0086\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u0087\u0001\u001a\u00020\u0017J1\u0010\u0086\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u0087\u0001\u001a\u00020\u00172\u0017\u0010\u0088\u0001\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130'\"\u0004\u0018\u00010\u0013¢\u0006\u0003\u0010\u0089\u0001J\u0010\u0010\u0086\u0001\u001a\u00020\u00062\u0007\u0010\u0086\u0001\u001a\u00020\u001aJ\u0010\u0010A\u001a\u00020\u00062\b\b\u0001\u0010A\u001a\u00020\u0017J\u0012\u0010\u008a\u0001\u001a\u00020\u00062\t\b\u0001\u0010\u008a\u0001\u001a\u00020\u0017J\u000e\u0010C\u001a\u00020\u00062\u0006\u0010C\u001a\u00020DJ\u0012\u0010E\u001a\u00020\u00062\b\b\u0002\u0010E\u001a\u00020 H\u0007J\u0010\u0010\u008b\u0001\u001a\u00020\u00062\u0007\u0010\u008c\u0001\u001a\u00020\u0015J'\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u000f2\u0016\b\u0002\u0010p\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`qR)\u0010\u0003\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\b\b0\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001aX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u0012\u0010\"\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010#\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0004\n\u0002\u0010!R\u0018\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0'X\u0082\u000e¢\u0006\u0004\n\u0002\u0010(R\u0016\u0010)\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010/\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`00\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00101\u001a\u0004\u0018\u00010\u00178\u0004@\u0004X\u0085\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R(\u00107\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fj\u0004\u0018\u0001`8X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010=\u001a\u0004\u0018\u00010\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001c\"\u0004\b?\u0010@R\u0016\u0010A\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010B\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020DX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008f\u0001"}, d2 = {"Lcom/maxkeppeler/sheets/core/Sheet;", "Lcom/maxkeppeler/sheets/core/SheetFragment;", "()V", "addOnComponents", "", "Lkotlin/Function1;", "", "Lcom/maxkeppeler/sheets/core/AddOnComponent;", "Lkotlin/ExtensionFunctionType;", "base", "Lcom/maxkeppeler/sheets/databinding/SheetsBaseBinding;", "cancelListener", "Lkotlin/Function0;", "Lcom/maxkeppeler/sheets/core/CancelListener;", "closeIconButton", "Lcom/maxkeppeler/sheets/core/IconButton;", "closeListener", "Lcom/maxkeppeler/sheets/core/CloseListener;", "coverAnimationView", "", "coverImage", "Lcom/maxkeppeler/sheets/core/Image;", "customLayoutHeight", "", "Ljava/lang/Integer;", "dialogTag", "", "getDialogTag", "()Ljava/lang/String;", "dismissListener", "Lcom/maxkeppeler/sheets/core/DismissListener;", "displayCloseButton", "", "Ljava/lang/Boolean;", "displayHandle", "displayNegativeButton", "displayPositiveButton", "displayToolbar", "iconButtons", "", "[Lcom/maxkeppeler/sheets/core/IconButton;", "negativeButtonDrawableRes", "negativeButtonStyle", "Lcom/maxkeppeler/sheets/core/ButtonStyle;", "negativeListener", "Lcom/maxkeppeler/sheets/core/NegativeListener;", "negativeText", "onCreateViewListeners", "Lcom/maxkeppeler/sheets/core/OnViewCreatedListener;", "positiveButtonDrawableRes", "getPositiveButtonDrawableRes", "()Ljava/lang/Integer;", "setPositiveButtonDrawableRes", "(Ljava/lang/Integer;)V", "positiveButtonStyle", "positiveListener", "Lcom/maxkeppeler/sheets/core/PositiveListener;", "getPositiveListener", "()Lkotlin/jvm/functions/Function0;", "setPositiveListener", "(Lkotlin/jvm/functions/Function0;)V", "positiveText", "getPositiveText", "setPositiveText", "(Ljava/lang/String;)V", "titleColor", "titleText", "topStyle", "Lcom/maxkeppeler/sheets/core/TopStyle;", "useCover", "addAddOnComponent", "addOnComponent", "addOnCreateViewListener", "iconButton", "dismiss", "displayButtonPositive", "display", "fade", "displayButtonsView", "displayToolbarExtraButton", "i", "displayToolbarTypeButton", "getCoverAnimationView", ExifInterface.GPS_DIRECTION_TRUE, "()Ljava/lang/Object;", "getTopStyle", "hideButtonPositive", "isLandscapeMode", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onClose", "onCreateLayoutView", "Landroid/view/View;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "saved", "Landroid/os/Bundle;", "onDismiss", "onNegative", "negativeRes", "drawableRes", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "savedInstanceState", "removeAddOnComponent", "removeOnCreateViewListener", "onCreateViewListener", "setButtonPositiveListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/maxkeppeler/sheets/core/ClickListener;", "setCoverAnimationView", "setToolbarExtraButtonColor", "color", "setToolbarExtraButtonDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "setToolbarExtraButtonListener", "setToolbarTypeButtonDrawable", "setToolbarTypeButtonListener", "setupBottomSheet", "setupButtonsView", "setupCoverSource", "imageSource", "Lcom/maxkeppeler/sheets/core/ImageSource;", "imageView", "Landroidx/appcompat/widget/AppCompatImageView;", "setupIconButtons", "setupTopBar", "setupTopStyle", "showButtonPositive", "title", "titleRes", "formatArgs", "(I[Ljava/lang/Object;)V", "titleColorRes", "withCoverImage", "image", "withIconButton", "Companion", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public abstract class Sheet extends SheetFragment {
    public static final boolean DEFAULT_DISPLAY_CLOSE_BUTTON = true;
    public static final boolean DEFAULT_DISPLAY_HANDLE = false;
    public static final int ICON_BUTTONS_AMOUNT_MAX = 3;
    private SheetsBaseBinding base;
    private Function0<Unit> cancelListener;
    private IconButton closeIconButton;
    private Function0<Unit> closeListener;
    private Object coverAnimationView;
    private Image coverImage;
    private Integer customLayoutHeight;
    private Function0<Unit> dismissListener;
    private Boolean displayCloseButton;
    private Boolean displayHandle;
    private Boolean displayToolbar;
    private Integer negativeButtonDrawableRes;
    private ButtonStyle negativeButtonStyle;
    private Function0<Unit> negativeListener;
    private String negativeText;
    private Integer positiveButtonDrawableRes;
    private ButtonStyle positiveButtonStyle;
    private Function0<Unit> positiveListener;
    private String positiveText;
    private Integer titleColor;
    private String titleText;
    private boolean useCover;
    private final String dialogTag = "Sheet";
    private List<Function1<Sheet, Unit>> addOnComponents = new ArrayList();
    private List<Function1<SheetsBaseBinding, Unit>> onCreateViewListeners = new ArrayList();
    private TopStyle topStyle = TopStyle.ABOVE_COVER;
    private boolean displayNegativeButton = true;
    private boolean displayPositiveButton = true;
    private IconButton[] iconButtons = new IconButton[3];

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    /* loaded from: classes5.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TopStyle.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[TopStyle.ABOVE_COVER.ordinal()] = 1;
            iArr[TopStyle.MIXED.ordinal()] = 2;
            iArr[TopStyle.BELOW_COVER.ordinal()] = 3;
        }
    }

    public abstract View onCreateLayoutView();

    @Override // com.maxkeppeler.sheets.core.SheetFragment
    public String getDialogTag() {
        return this.dialogTag;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Function0<Unit> getPositiveListener() {
        return this.positiveListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setPositiveListener(Function0<Unit> function0) {
        this.positiveListener = function0;
    }

    protected final String getPositiveText() {
        return this.positiveText;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setPositiveText(String str) {
        this.positiveText = str;
    }

    protected final Integer getPositiveButtonDrawableRes() {
        return this.positiveButtonDrawableRes;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setPositiveButtonDrawableRes(Integer num) {
        this.positiveButtonDrawableRes = num;
    }

    public final void topStyle(TopStyle topStyle) {
        Intrinsics.checkNotNullParameter(topStyle, "topStyle");
        this.topStyle = topStyle;
    }

    public final void negativeButtonStyle(ButtonStyle negativeButtonStyle) {
        Intrinsics.checkNotNullParameter(negativeButtonStyle, "negativeButtonStyle");
        this.negativeButtonStyle = negativeButtonStyle;
    }

    public final void positiveButtonStyle(ButtonStyle positiveButtonStyle) {
        Intrinsics.checkNotNullParameter(positiveButtonStyle, "positiveButtonStyle");
        this.positiveButtonStyle = positiveButtonStyle;
    }

    public final void withCoverImage(Image image) {
        Intrinsics.checkNotNullParameter(image, "image");
        this.coverImage = image;
        this.useCover = true;
    }

    public final void closeIconButton(IconButton iconButton) {
        Intrinsics.checkNotNullParameter(iconButton, "iconButton");
        this.closeIconButton = iconButton;
    }

    public final void displayNegativeButton(boolean displayNegativeButton) {
        this.displayNegativeButton = displayNegativeButton;
    }

    public final void displayPositiveButton(boolean displayPositiveButton) {
        this.displayPositiveButton = displayPositiveButton;
    }

    public static /* synthetic */ void displayToolbar$default(Sheet sheet, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayToolbar");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        sheet.displayToolbar(z);
    }

    public final void displayToolbar(boolean displayToolbar) {
        this.displayToolbar = Boolean.valueOf(displayToolbar);
    }

    public static /* synthetic */ void displayCloseButton$default(Sheet sheet, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayCloseButton");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        sheet.displayCloseButton(z);
    }

    public final void displayCloseButton(boolean displayCloseButton) {
        this.displayCloseButton = Boolean.valueOf(displayCloseButton);
    }

    public static /* synthetic */ void displayHandle$default(Sheet sheet, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayHandle");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        sheet.displayHandle(z);
    }

    public final void displayHandle(boolean displayHandle) {
        this.displayHandle = Boolean.valueOf(displayHandle);
    }

    public final void title(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.titleText = title;
    }

    public final void title(int titleRes) {
        this.titleText = getWindowContext().getString(titleRes);
    }

    public final void title(int titleRes, Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        this.titleText = getWindowContext().getString(titleRes, Arrays.copyOf(formatArgs, formatArgs.length));
    }

    public final void titleColorRes(int titleColorRes) {
        this.titleColor = Integer.valueOf(ContextCompat.getColor(getWindowContext(), titleColorRes));
    }

    public final void titleColor(int titleColor) {
        this.titleColor = Integer.valueOf(titleColor);
    }

    public final void onNegative(Function0<Unit> negativeListener) {
        Intrinsics.checkNotNullParameter(negativeListener, "negativeListener");
        this.negativeListener = negativeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onNegative$default(Sheet sheet, int i, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNegative");
        }
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        sheet.onNegative(i, (Function0<Unit>) function0);
    }

    public final void onNegative(int negativeRes, Function0<Unit> negativeListener) {
        this.negativeText = getWindowContext().getString(negativeRes);
        this.negativeListener = negativeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onNegative$default(Sheet sheet, String str, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNegative");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        sheet.onNegative(str, (Function0<Unit>) function0);
    }

    public final void onNegative(String negativeText, Function0<Unit> negativeListener) {
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        this.negativeText = negativeText;
        this.negativeListener = negativeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onNegative$default(Sheet sheet, int i, int i2, Function0 function0, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNegative");
        }
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        sheet.onNegative(i, i2, (Function0<Unit>) function0);
    }

    public final void onNegative(int negativeRes, int drawableRes, Function0<Unit> negativeListener) {
        this.negativeText = getWindowContext().getString(negativeRes);
        this.negativeButtonDrawableRes = Integer.valueOf(drawableRes);
        this.negativeListener = negativeListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void onNegative$default(Sheet sheet, String str, int i, Function0 function0, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onNegative");
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        sheet.onNegative(str, i, (Function0<Unit>) function0);
    }

    public final void onNegative(String negativeText, int drawableRes, Function0<Unit> negativeListener) {
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        this.negativeText = negativeText;
        this.negativeButtonDrawableRes = Integer.valueOf(drawableRes);
        this.negativeListener = negativeListener;
    }

    public final void onDismiss(Function0<Unit> dismissListener) {
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        this.dismissListener = dismissListener;
    }

    public final void onCancel(Function0<Unit> cancelListener) {
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        this.cancelListener = cancelListener;
    }

    public final void onClose(Function0<Unit> closeListener) {
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.closeListener = closeListener;
    }

    public final void customLayoutHeight(int customLayoutHeight) {
        this.customLayoutHeight = Integer.valueOf(customLayoutHeight);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        Function0<Unit> function02 = this.closeListener;
        if (function02 != null) {
            function02.invoke();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        Function0<Unit> function0 = this.cancelListener;
        if (function0 != null) {
            function0.invoke();
        }
        Function0<Unit> function02 = this.closeListener;
        if (function02 != null) {
            function02.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void withIconButton$default(Sheet sheet, IconButton iconButton, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withIconButton");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        sheet.withIconButton(iconButton, function0);
    }

    public final void withIconButton(IconButton iconButton, Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(iconButton, "iconButton");
        IconButton[] iconButtonArr = this.iconButtons;
        int length = iconButtonArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (iconButtonArr[i] == null) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            throw new IllegalStateException("You can only add 3 icon buttons.");
        }
        IconButton[] iconButtonArr2 = this.iconButtons;
        iconButton.listener$core(listener);
        Unit unit = Unit.INSTANCE;
        iconButtonArr2[i] = iconButton;
    }

    public final TopStyle getTopStyle() {
        return this.topStyle;
    }

    public static /* synthetic */ void useCover$default(Sheet sheet, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: useCover");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        sheet.useCover(z);
    }

    public final void useCover(boolean useCover) {
        this.useCover = useCover;
    }

    public final <T> T getCoverAnimationView() {
        return (T) this.coverAnimationView;
    }

    public final void setCoverAnimationView(Object coverAnimationView) {
        Intrinsics.checkNotNullParameter(coverAnimationView, "coverAnimationView");
        this.coverAnimationView = coverAnimationView;
    }

    public final void addOnCreateViewListener(Function1<? super SheetsBaseBinding, Unit> onCreateViewListeners) {
        Intrinsics.checkNotNullParameter(onCreateViewListeners, "onCreateViewListeners");
        this.onCreateViewListeners.add(onCreateViewListeners);
    }

    public final void removeOnCreateViewListener(Function1<? super SheetsBaseBinding, Unit> onCreateViewListener) {
        Intrinsics.checkNotNullParameter(onCreateViewListener, "onCreateViewListener");
        this.onCreateViewListeners.remove(onCreateViewListener);
    }

    public final void addAddOnComponent(Function1<? super Sheet, Unit> addOnComponent) {
        Intrinsics.checkNotNullParameter(addOnComponent, "addOnComponent");
        this.addOnComponents.add(addOnComponent);
    }

    public final void removeAddOnComponent(Function1<? super Sheet, Unit> addOnComponent) {
        Intrinsics.checkNotNullParameter(addOnComponent, "addOnComponent");
        this.addOnComponents.remove(addOnComponent);
    }

    private final boolean isLandscapeMode() {
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "this.resources");
        return resources.getConfiguration().orientation == 2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle saved) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (saved != null) {
            dismiss();
            return null;
        }
        SheetsBaseBinding inflate = SheetsBaseBinding.inflate(LayoutInflater.from(getActivity()), container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "SheetsBaseBinding.inflat…ivity), container, false)");
        this.base = inflate;
        View onCreateLayoutView = onCreateLayoutView();
        Integer num = this.customLayoutHeight;
        if (num != null) {
            int intValue = num.intValue();
            SheetsBaseBinding sheetsBaseBinding = this.base;
            if (sheetsBaseBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            LinearLayout linearLayout = sheetsBaseBinding.layout;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "base.layout");
            linearLayout.getLayoutParams().height = intValue;
        }
        SheetsBaseBinding sheetsBaseBinding2 = this.base;
        if (sheetsBaseBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        sheetsBaseBinding2.layout.addView(onCreateLayoutView);
        SheetsBaseBinding sheetsBaseBinding3 = this.base;
        if (sheetsBaseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        return sheetsBaseBinding3.getRoot();
    }

    @Override // com.maxkeppeler.sheets.core.SheetFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupBottomSheet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f1, code lost:
    
        if (r3 != null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void setupBottomSheet() {
        boolean isDisplayHandle;
        boolean z;
        Boolean bool;
        boolean isDisplayToolbar;
        final boolean z2;
        boolean z3;
        SheetsBaseBinding sheetsBaseBinding;
        Iterator<T> it;
        Drawable drawable;
        boolean isDisplayCloseButton;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
        final int iconColor = ThemeExtKt.getIconColor(requireContext);
        Boolean bool2 = this.displayHandle;
        if (bool2 != null) {
            isDisplayHandle = bool2.booleanValue();
        } else {
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext()");
            isDisplayHandle = ThemeExtKt.isDisplayHandle(requireContext2, false);
        }
        final boolean z4 = isDisplayHandle;
        if (this.titleText != null) {
            if (!(this.iconButtons.length == 0)) {
                z = true;
                bool = this.displayToolbar;
                if (bool == null) {
                    isDisplayToolbar = bool.booleanValue();
                } else {
                    Context requireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext()");
                    isDisplayToolbar = ThemeExtKt.isDisplayToolbar(requireContext3, z);
                }
                z2 = isDisplayToolbar;
                if (getSheetStyle() == SheetStyle.BOTTOM_SHEET) {
                    Boolean bool3 = this.displayCloseButton;
                    if (bool3 != null) {
                        isDisplayCloseButton = bool3.booleanValue();
                    } else {
                        Context requireContext4 = requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext()");
                        isDisplayCloseButton = ThemeExtKt.isDisplayCloseButton(requireContext4, true);
                    }
                    if (isDisplayCloseButton) {
                        z3 = true;
                        sheetsBaseBinding = this.base;
                        if (sheetsBaseBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("base");
                        }
                        SheetsHandle handle = sheetsBaseBinding.handle;
                        Intrinsics.checkNotNullExpressionValue(handle, "handle");
                        handle.setVisibility(z4 ? 0 : 8);
                        SheetsViewTopBinding top = sheetsBaseBinding.top;
                        Intrinsics.checkNotNullExpressionValue(top, "top");
                        ConstraintLayout root = top.getRoot();
                        Intrinsics.checkNotNullExpressionValue(root, "top.root");
                        root.setVisibility(z2 ? 0 : 8);
                        SheetsIcon sheetsIcon = sheetsBaseBinding.top.btnClose;
                        Intrinsics.checkNotNullExpressionValue(sheetsIcon, "top.btnClose");
                        sheetsIcon.setVisibility((z2 || !z3) ? 8 : 0);
                        if (z2) {
                            setupTopBar();
                            String str = this.titleText;
                            if (str != null) {
                                SheetsTitle sheetsTitle = sheetsBaseBinding.top.title;
                                Intrinsics.checkNotNullExpressionValue(sheetsTitle, "top.title");
                                sheetsTitle.setText(str);
                            }
                            Integer num = this.titleColor;
                            if (num != null) {
                                sheetsBaseBinding.top.title.setTextColor(num.intValue());
                            }
                            if (z3) {
                                IconButton iconButton = this.closeIconButton;
                                if (iconButton != null) {
                                    Integer drawableRes = iconButton.getDrawableRes();
                                    if (drawableRes != null) {
                                        drawable = ContextCompat.getDrawable(requireContext(), drawableRes.intValue());
                                    }
                                    drawable = iconButton.getDrawable();
                                    sheetsBaseBinding.top.btnClose.setImageDrawable(drawable);
                                    SheetsIcon sheetsIcon2 = sheetsBaseBinding.top.btnClose;
                                    Integer drawableColor = iconButton.getDrawableColor();
                                    sheetsIcon2.setColorFilter(drawableColor != null ? ContextCompat.getColor(requireContext(), drawableColor.intValue()) : iconColor);
                                }
                                final boolean z5 = z3;
                                sheetsBaseBinding.top.btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.maxkeppeler.sheets.core.Sheet$setupBottomSheet$$inlined$with$lambda$1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        Sheet.this.dismiss();
                                    }
                                });
                            }
                        }
                        sheetsBaseBinding.top.btnType.setColorFilter(iconColor);
                        sheetsBaseBinding.top.btnExtra1.setColorFilter(iconColor);
                        sheetsBaseBinding.top.btnExtra2.setColorFilter(iconColor);
                        sheetsBaseBinding.top.btnExtra3.setColorFilter(iconColor);
                        setupIconButtons();
                        setupButtonsView();
                        it = this.onCreateViewListeners.iterator();
                        while (it.hasNext()) {
                            Function1 function1 = (Function1) it.next();
                            SheetsBaseBinding sheetsBaseBinding2 = this.base;
                            if (sheetsBaseBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("base");
                            }
                            function1.invoke(sheetsBaseBinding2);
                        }
                    }
                }
                z3 = false;
                sheetsBaseBinding = this.base;
                if (sheetsBaseBinding == null) {
                }
                SheetsHandle handle2 = sheetsBaseBinding.handle;
                Intrinsics.checkNotNullExpressionValue(handle2, "handle");
                handle2.setVisibility(z4 ? 0 : 8);
                SheetsViewTopBinding top2 = sheetsBaseBinding.top;
                Intrinsics.checkNotNullExpressionValue(top2, "top");
                ConstraintLayout root2 = top2.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "top.root");
                root2.setVisibility(z2 ? 0 : 8);
                SheetsIcon sheetsIcon3 = sheetsBaseBinding.top.btnClose;
                Intrinsics.checkNotNullExpressionValue(sheetsIcon3, "top.btnClose");
                sheetsIcon3.setVisibility((z2 || !z3) ? 8 : 0);
                if (z2) {
                }
                sheetsBaseBinding.top.btnType.setColorFilter(iconColor);
                sheetsBaseBinding.top.btnExtra1.setColorFilter(iconColor);
                sheetsBaseBinding.top.btnExtra2.setColorFilter(iconColor);
                sheetsBaseBinding.top.btnExtra3.setColorFilter(iconColor);
                setupIconButtons();
                setupButtonsView();
                it = this.onCreateViewListeners.iterator();
                while (it.hasNext()) {
                }
            }
        }
        z = false;
        bool = this.displayToolbar;
        if (bool == null) {
        }
        z2 = isDisplayToolbar;
        if (getSheetStyle() == SheetStyle.BOTTOM_SHEET) {
        }
        z3 = false;
        sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
        }
        SheetsHandle handle22 = sheetsBaseBinding.handle;
        Intrinsics.checkNotNullExpressionValue(handle22, "handle");
        handle22.setVisibility(z4 ? 0 : 8);
        SheetsViewTopBinding top22 = sheetsBaseBinding.top;
        Intrinsics.checkNotNullExpressionValue(top22, "top");
        ConstraintLayout root22 = top22.getRoot();
        Intrinsics.checkNotNullExpressionValue(root22, "top.root");
        root22.setVisibility(z2 ? 0 : 8);
        SheetsIcon sheetsIcon32 = sheetsBaseBinding.top.btnClose;
        Intrinsics.checkNotNullExpressionValue(sheetsIcon32, "top.btnClose");
        sheetsIcon32.setVisibility((z2 || !z3) ? 8 : 0);
        if (z2) {
        }
        sheetsBaseBinding.top.btnType.setColorFilter(iconColor);
        sheetsBaseBinding.top.btnExtra1.setColorFilter(iconColor);
        sheetsBaseBinding.top.btnExtra2.setColorFilter(iconColor);
        sheetsBaseBinding.top.btnExtra3.setColorFilter(iconColor);
        setupIconButtons();
        setupButtonsView();
        it = this.onCreateViewListeners.iterator();
        while (it.hasNext()) {
        }
    }

    private final void setupTopBar() {
        if (isLandscapeMode()) {
            return;
        }
        if (this.useCover) {
            setupTopStyle();
        }
        Image image = this.coverImage;
        if (image != null) {
            Image image2 = image;
            SheetsBaseBinding sheetsBaseBinding = this.base;
            if (sheetsBaseBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            ShapeableImageView shapeableImageView = sheetsBaseBinding.top.coverImage;
            Intrinsics.checkNotNullExpressionValue(shapeableImageView, "base.top.coverImage");
            setupCoverSource(image2, shapeableImageView);
            SheetsBaseBinding sheetsBaseBinding2 = this.base;
            if (sheetsBaseBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            ShapeableImageView shapeableImageView2 = sheetsBaseBinding2.top.coverImage;
            Intrinsics.checkNotNullExpressionValue(shapeableImageView2, "base.top.coverImage");
            ShapeableImageView shapeableImageView3 = shapeableImageView2;
            Image image3 = this.coverImage;
            Object any$core = image3 != null ? image3.getAny$core() : null;
            Context context = shapeableImageView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "fun ImageView.loadAny(\n    data: Any?,\n    imageLoader: ImageLoader = context.imageLoader,\n    builder: ImageRequest.Builder.() -> Unit = {}\n): Disposable {\n    val request = ImageRequest.Builder(context)\n        .data(data)\n        .target(this)\n        .apply(builder)\n        .build()\n    return imageLoader.enqueue(request)\n}");
            Coil coil2 = Coil.INSTANCE;
            ImageLoader imageLoader = Coil.imageLoader(context);
            Context context2 = shapeableImageView3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            ImageRequest.Builder target = new ImageRequest.Builder(context2).data(any$core).target(shapeableImageView3);
            image.getCoilRequestBuilder$core().invoke(target);
            imageLoader.enqueue(target.build());
        }
    }

    public final void setupCoverSource(ImageSource imageSource, AppCompatImageView imageView) {
        String dimensionRatio;
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (isLandscapeMode()) {
            return;
        }
        Ratio ratio = imageSource.getRatio();
        if (ratio != null && (dimensionRatio = ratio.getDimensionRatio()) != null) {
            SheetsBaseBinding sheetsBaseBinding = this.base;
            if (sheetsBaseBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            LinearLayout linearLayout = sheetsBaseBinding.top.cover;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "base.top.cover");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ((ConstraintLayout.LayoutParams) layoutParams).dimensionRatio = dimensionRatio;
        }
        Function1<AppCompatImageView, Unit> imageViewBuilder$core = imageSource.getImageViewBuilder$core();
        if (imageViewBuilder$core != null) {
            imageViewBuilder$core.invoke(imageView);
        }
        SheetsBaseBinding sheetsBaseBinding2 = this.base;
        if (sheetsBaseBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        LinearLayout linearLayout2 = sheetsBaseBinding2.top.cover;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "base.top.cover");
        linearLayout2.setVisibility(0);
    }

    private final void setupTopStyle() {
        Float cornerRadius;
        if (this.topStyle != TopStyle.ABOVE_COVER) {
            Integer cornerFamily = getCornerFamily();
            if (cornerFamily == null) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext()");
                cornerFamily = ThemeExtKt.getCornerFamily(requireContext);
            }
            int intValue = cornerFamily != null ? cornerFamily.intValue() : 0;
            Float cornerRadiusDp = getCornerRadiusDp();
            if (cornerRadiusDp != null) {
                cornerRadius = Float.valueOf(DisplayExtKt.toDp(cornerRadiusDp.floatValue()));
            } else {
                Context requireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext()");
                cornerRadius = ThemeExtKt.getCornerRadius(requireContext2);
            }
            float floatValue = cornerRadius != null ? cornerRadius.floatValue() : DisplayExtKt.toDp(16.0f);
            SheetsBaseBinding sheetsBaseBinding = this.base;
            if (sheetsBaseBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            ShapeableImageView shapeableImageView = sheetsBaseBinding.top.coverImage;
            Intrinsics.checkNotNullExpressionValue(shapeableImageView, "base.top.coverImage");
            ShapeAppearanceModel.Builder builder = new ShapeAppearanceModel().toBuilder();
            builder.setTopRightCorner(intValue, floatValue);
            builder.setTopLeftCorner(intValue, floatValue);
            Unit unit = Unit.INSTANCE;
            shapeableImageView.setShapeAppearanceModel(builder.build());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[this.topStyle.ordinal()];
        if (i == 2) {
            SheetsBaseBinding sheetsBaseBinding2 = this.base;
            if (sheetsBaseBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            LinearLayout linearLayout = sheetsBaseBinding2.top.cover;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "base.top.cover");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topToTop = 0;
            SheetsBaseBinding sheetsBaseBinding3 = this.base;
            if (sheetsBaseBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetsTitle sheetsTitle = sheetsBaseBinding3.top.title;
            Intrinsics.checkNotNullExpressionValue(sheetsTitle, "base.top.title");
            layoutParams2.bottomToTop = sheetsTitle.getId();
            SheetsBaseBinding sheetsBaseBinding4 = this.base;
            if (sheetsBaseBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetsTitle sheetsTitle2 = sheetsBaseBinding4.top.title;
            Intrinsics.checkNotNullExpressionValue(sheetsTitle2, "base.top.title");
            ViewGroup.LayoutParams layoutParams3 = sheetsTitle2.getLayoutParams();
            if (layoutParams3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            SheetsBaseBinding sheetsBaseBinding5 = this.base;
            if (sheetsBaseBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetsDivider sheetsDivider = sheetsBaseBinding5.top.divider;
            Intrinsics.checkNotNullExpressionValue(sheetsDivider, "base.top.divider");
            layoutParams4.bottomToTop = sheetsDivider.getId();
            SheetsBaseBinding sheetsBaseBinding6 = this.base;
            if (sheetsBaseBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            LinearLayout linearLayout2 = sheetsBaseBinding6.top.cover;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "base.top.cover");
            layoutParams4.topToBottom = linearLayout2.getId();
            layoutParams4.startToStart = 0;
            layoutParams4.endToEnd = 0;
            layoutParams4.setMargins(DisplayExtKt.toDp(16), 0, 0, 0);
            SheetsBaseBinding sheetsBaseBinding7 = this.base;
            if (sheetsBaseBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetsIcon sheetsIcon = sheetsBaseBinding7.top.btnType;
            Intrinsics.checkNotNullExpressionValue(sheetsIcon, "base.top.btnType");
            ViewGroup.LayoutParams layoutParams5 = sheetsIcon.getLayoutParams();
            if (layoutParams5 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            layoutParams6.topToTop = 0;
            layoutParams6.bottomToTop = -1;
            SheetsBaseBinding sheetsBaseBinding8 = this.base;
            if (sheetsBaseBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            Guideline guideline = sheetsBaseBinding8.top.guideline;
            Intrinsics.checkNotNullExpressionValue(guideline, "base.top.guideline");
            layoutParams6.bottomToBottom = guideline.getId();
            SheetsBaseBinding sheetsBaseBinding9 = this.base;
            if (sheetsBaseBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetsIcon sheetsIcon2 = sheetsBaseBinding9.top.btnClose;
            Intrinsics.checkNotNullExpressionValue(sheetsIcon2, "base.top.btnClose");
            ViewGroup.LayoutParams layoutParams7 = sheetsIcon2.getLayoutParams();
            if (layoutParams7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ((ConstraintLayout.LayoutParams) layoutParams7).topToTop = 0;
            return;
        }
        if (i != 3) {
            return;
        }
        SheetsBaseBinding sheetsBaseBinding10 = this.base;
        if (sheetsBaseBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        LinearLayout linearLayout3 = sheetsBaseBinding10.top.cover;
        Intrinsics.checkNotNullExpressionValue(linearLayout3, "base.top.cover");
        ViewGroup.LayoutParams layoutParams8 = linearLayout3.getLayoutParams();
        if (layoutParams8 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams8;
        layoutParams9.topToTop = 0;
        SheetsBaseBinding sheetsBaseBinding11 = this.base;
        if (sheetsBaseBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsTitle sheetsTitle3 = sheetsBaseBinding11.top.title;
        Intrinsics.checkNotNullExpressionValue(sheetsTitle3, "base.top.title");
        layoutParams9.bottomToTop = sheetsTitle3.getId();
        SheetsBaseBinding sheetsBaseBinding12 = this.base;
        if (sheetsBaseBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsTitle sheetsTitle4 = sheetsBaseBinding12.top.title;
        Intrinsics.checkNotNullExpressionValue(sheetsTitle4, "base.top.title");
        ViewGroup.LayoutParams layoutParams10 = sheetsTitle4.getLayoutParams();
        if (layoutParams10 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams11 = (ConstraintLayout.LayoutParams) layoutParams10;
        SheetsBaseBinding sheetsBaseBinding13 = this.base;
        if (sheetsBaseBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsDivider sheetsDivider2 = sheetsBaseBinding13.top.divider;
        Intrinsics.checkNotNullExpressionValue(sheetsDivider2, "base.top.divider");
        layoutParams11.bottomToTop = sheetsDivider2.getId();
        SheetsBaseBinding sheetsBaseBinding14 = this.base;
        if (sheetsBaseBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        LinearLayout linearLayout4 = sheetsBaseBinding14.top.cover;
        Intrinsics.checkNotNullExpressionValue(linearLayout4, "base.top.cover");
        layoutParams11.topToBottom = linearLayout4.getId();
        SheetsBaseBinding sheetsBaseBinding15 = this.base;
        if (sheetsBaseBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsIcon sheetsIcon3 = sheetsBaseBinding15.top.btnType;
        Intrinsics.checkNotNullExpressionValue(sheetsIcon3, "base.top.btnType");
        ViewGroup.LayoutParams layoutParams12 = sheetsIcon3.getLayoutParams();
        if (layoutParams12 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams13 = (ConstraintLayout.LayoutParams) layoutParams12;
        layoutParams13.topToTop = -1;
        layoutParams13.bottomToBottom = -1;
        SheetsBaseBinding sheetsBaseBinding16 = this.base;
        if (sheetsBaseBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsDivider sheetsDivider3 = sheetsBaseBinding16.top.divider;
        Intrinsics.checkNotNullExpressionValue(sheetsDivider3, "base.top.divider");
        layoutParams13.bottomToTop = sheetsDivider3.getId();
        SheetsBaseBinding sheetsBaseBinding17 = this.base;
        if (sheetsBaseBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        LinearLayout linearLayout5 = sheetsBaseBinding17.top.cover;
        Intrinsics.checkNotNullExpressionValue(linearLayout5, "base.top.cover");
        layoutParams13.topToBottom = linearLayout5.getId();
        SheetsBaseBinding sheetsBaseBinding18 = this.base;
        if (sheetsBaseBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsIcon sheetsIcon4 = sheetsBaseBinding18.top.btnClose;
        Intrinsics.checkNotNullExpressionValue(sheetsIcon4, "base.top.btnClose");
        ViewGroup.LayoutParams layoutParams14 = sheetsIcon4.getLayoutParams();
        if (layoutParams14 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams15 = (ConstraintLayout.LayoutParams) layoutParams14;
        SheetsBaseBinding sheetsBaseBinding19 = this.base;
        if (sheetsBaseBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsDivider sheetsDivider4 = sheetsBaseBinding19.top.divider;
        Intrinsics.checkNotNullExpressionValue(sheetsDivider4, "base.top.divider");
        layoutParams15.bottomToTop = sheetsDivider4.getId();
        SheetsBaseBinding sheetsBaseBinding20 = this.base;
        if (sheetsBaseBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        LinearLayout linearLayout6 = sheetsBaseBinding20.top.cover;
        Intrinsics.checkNotNullExpressionValue(linearLayout6, "base.top.cover");
        layoutParams15.topToBottom = linearLayout6.getId();
        layoutParams15.topToTop = -1;
    }

    private final void setupIconButtons() {
        int i = 0;
        for (Object obj : ArraysKt.filterNotNull(this.iconButtons)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            IconButton iconButton = (IconButton) obj;
            Drawable drawable = iconButton.getDrawable();
            if (drawable != null) {
                setToolbarExtraButtonDrawable(i, drawable);
            }
            Integer drawableRes = iconButton.getDrawableRes();
            if (drawableRes != null) {
                setToolbarExtraButtonDrawable(i, drawableRes.intValue());
            }
            Integer drawableColor = iconButton.getDrawableColor();
            if (drawableColor != null) {
                setToolbarExtraButtonColor(i, drawableColor.intValue());
            }
            Function0<Unit> listener$core = iconButton.getListener$core();
            if (listener$core != null) {
                setToolbarExtraButtonListener(i, listener$core);
            }
            displayToolbarExtraButton(i);
            i = i2;
        }
    }

    private final void setToolbarExtraButtonDrawable(int i, int drawableRes) {
        setToolbarExtraButtonDrawable(i, ContextCompat.getDrawable(requireContext(), drawableRes));
    }

    private final void setToolbarExtraButtonColor(int i, int color) {
        SheetsIcon sheetsIcon;
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsViewTopBinding sheetsViewTopBinding = sheetsBaseBinding.top;
        if (i == 0) {
            sheetsIcon = sheetsViewTopBinding.btnExtra1;
        } else if (i == 1) {
            sheetsIcon = sheetsViewTopBinding.btnExtra2;
        } else {
            sheetsIcon = sheetsViewTopBinding.btnExtra3;
        }
        sheetsIcon.setColorFilter(ContextCompat.getColor(requireContext(), color));
    }

    private final void setToolbarExtraButtonDrawable(int i, Drawable drawable) {
        SheetsIcon sheetsIcon;
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsViewTopBinding sheetsViewTopBinding = sheetsBaseBinding.top;
        if (i == 0) {
            sheetsIcon = sheetsViewTopBinding.btnExtra1;
        } else if (i == 1) {
            sheetsIcon = sheetsViewTopBinding.btnExtra2;
        } else {
            sheetsIcon = sheetsViewTopBinding.btnExtra3;
        }
        sheetsIcon.setImageDrawable(drawable);
    }

    private final void displayToolbarExtraButton(int i) {
        SheetsIcon sheetsIcon;
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsViewTopBinding sheetsViewTopBinding = sheetsBaseBinding.top;
        if (i == 0) {
            sheetsIcon = sheetsViewTopBinding.btnExtra1;
        } else if (i == 1) {
            sheetsIcon = sheetsViewTopBinding.btnExtra2;
        } else {
            sheetsIcon = sheetsViewTopBinding.btnExtra3;
        }
        Intrinsics.checkNotNullExpressionValue(sheetsIcon, "when (i) {\n             …> btnExtra3\n            }");
        sheetsIcon.setVisibility(0);
    }

    private final void setupButtonsView() {
        if (this.displayNegativeButton) {
            SheetsBaseBinding sheetsBaseBinding = this.base;
            if (sheetsBaseBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetButtonContainer sheetButtonContainer = sheetsBaseBinding.buttons.btnNegativeContainer;
            ButtonStyle buttonStyle = this.negativeButtonStyle;
            String str = this.negativeText;
            if (str == null) {
                str = getString(R.string.sheets_cancel);
                Intrinsics.checkNotNullExpressionValue(str, "getString(R.string.sheets_cancel)");
            }
            sheetButtonContainer.setupNegativeButton(buttonStyle, str, this.negativeButtonDrawableRes, new Function0<Unit>() { // from class: com.maxkeppeler.sheets.core.Sheet$setupButtonsView$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0 function0;
                    function0 = Sheet.this.negativeListener;
                    if (function0 != null) {
                    }
                    Sheet.this.dismiss();
                }
            });
        }
        if (this.displayPositiveButton) {
            SheetsBaseBinding sheetsBaseBinding2 = this.base;
            if (sheetsBaseBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("base");
            }
            SheetButtonContainer sheetButtonContainer2 = sheetsBaseBinding2.buttons.btnPositiveContainer;
            ButtonStyle buttonStyle2 = this.positiveButtonStyle;
            String str2 = this.positiveText;
            if (str2 == null) {
                str2 = getString(R.string.sheets_ok);
                Intrinsics.checkNotNullExpressionValue(str2, "getString(R.string.sheets_ok)");
            }
            sheetButtonContainer2.setupPositiveButton(buttonStyle2, str2, this.positiveButtonDrawableRes, new Function0<Unit>() { // from class: com.maxkeppeler.sheets.core.Sheet$setupButtonsView$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Function0<Unit> positiveListener = Sheet.this.getPositiveListener();
                    if (positiveListener != null) {
                        positiveListener.invoke();
                    }
                    Sheet.this.dismiss();
                }
            });
        }
    }

    public static /* synthetic */ void displayButtonPositive$default(Sheet sheet, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayButtonPositive");
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        sheet.displayButtonPositive(z, z2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void displayButtonPositive(boolean display, boolean fade) {
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        sheetsBaseBinding.buttons.btnPositiveContainer.positiveButtonClickable(display);
        if (display) {
            showButtonPositive(fade);
        } else {
            hideButtonPositive(fade);
        }
    }

    private final void showButtonPositive(boolean fade) {
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetButtonContainer sheetButtonContainer = sheetsBaseBinding.buttons.btnPositiveContainer;
        if (fade) {
            AnimationExtKt.fadeIn$default(sheetButtonContainer, 0.0f, 0L, null, 7, null);
        } else {
            AnimationExtKt.fadeIn$default(sheetButtonContainer, 0.0f, 0L, null, 5, null);
        }
        SheetsBaseBinding sheetsBaseBinding2 = this.base;
        if (sheetsBaseBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetButtonContainer sheetButtonContainer2 = sheetsBaseBinding2.buttons.btnPositiveContainer;
        Intrinsics.checkNotNullExpressionValue(sheetButtonContainer2, "base.buttons.btnPositiveContainer");
        sheetButtonContainer2.setClickable(true);
    }

    private final void hideButtonPositive(boolean fade) {
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetButtonContainer sheetButtonContainer = sheetsBaseBinding.buttons.btnPositiveContainer;
        if (fade) {
            AnimationExtKt.fadeOut$default(sheetButtonContainer, 0.0f, 0L, null, 7, null);
        } else {
            AnimationExtKt.fadeOut$default(sheetButtonContainer, 0.0f, 0L, null, 5, null);
        }
        SheetsBaseBinding sheetsBaseBinding2 = this.base;
        if (sheetsBaseBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetButtonContainer sheetButtonContainer2 = sheetsBaseBinding2.buttons.btnPositiveContainer;
        Intrinsics.checkNotNullExpressionValue(sheetButtonContainer2, "base.buttons.btnPositiveContainer");
        sheetButtonContainer2.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void displayButtonsView(boolean display) {
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsViewButtonsBinding sheetsViewButtonsBinding = sheetsBaseBinding.buttons;
        Intrinsics.checkNotNullExpressionValue(sheetsViewButtonsBinding, "base.buttons");
        ConstraintLayout root = sheetsViewButtonsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "base.buttons.root");
        root.setVisibility(display ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setButtonPositiveListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        sheetsBaseBinding.buttons.btnPositiveContainer.positiveButtonListener(listener);
    }

    protected final void setToolbarTypeButtonListener(final Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        sheetsBaseBinding.top.btnType.setOnClickListener(new View.OnClickListener() { // from class: com.maxkeppeler.sheets.core.Sheet$setToolbarTypeButtonListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
    }

    protected final void setToolbarTypeButtonDrawable(int drawableRes) {
        Drawable drawable = ContextCompat.getDrawable(requireContext(), drawableRes);
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        sheetsBaseBinding.top.btnType.setImageDrawable(drawable);
        SheetsBaseBinding sheetsBaseBinding2 = this.base;
        if (sheetsBaseBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsIcon sheetsIcon = sheetsBaseBinding2.top.btnType;
        Intrinsics.checkNotNullExpressionValue(sheetsIcon, "base.top.btnType");
        sheetsIcon.setVisibility(0);
    }

    protected final void displayToolbarTypeButton(boolean display) {
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsIcon sheetsIcon = sheetsBaseBinding.top.btnType;
        Intrinsics.checkNotNullExpressionValue(sheetsIcon, "base.top.btnType");
        sheetsIcon.setVisibility(display ? 0 : 8);
    }

    private final void setToolbarExtraButtonListener(final int i, final Function0<Unit> listener) {
        SheetsIcon sheetsIcon;
        SheetsBaseBinding sheetsBaseBinding = this.base;
        if (sheetsBaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("base");
        }
        SheetsViewTopBinding sheetsViewTopBinding = sheetsBaseBinding.top;
        if (i == 0) {
            sheetsIcon = sheetsViewTopBinding.btnExtra1;
        } else if (i == 1) {
            sheetsIcon = sheetsViewTopBinding.btnExtra2;
        } else {
            sheetsIcon = sheetsViewTopBinding.btnExtra3;
        }
        sheetsIcon.setOnClickListener(new View.OnClickListener() { // from class: com.maxkeppeler.sheets.core.Sheet$setToolbarExtraButtonListener$$inlined$with$lambda$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                listener.invoke();
            }
        });
    }
}
