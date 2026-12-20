package p193m3;

import H3.b;
import J2.a;
import L3.c;
import N3.h;
import N3.i;
import android.app.Activity;
import android.app.Application;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.HandlerThread;
import android.util.Base64;
import androidx.fragment.app.ActivityC1473j;
import com.emarsys.core.activity.ActivityLifecycleActionRegistry;
import com.emarsys.core.activity.ActivityLifecycleWatchdog;
import com.emarsys.core.storage.BooleanStorage;
import com.emarsys.core.storage.CoreStorageKey;
import com.emarsys.core.util.batch.BatchingShardTrigger;
import com.emarsys.mobileengage.storage.MobileEngageStorageKey;
import com.emarsys.predict.storage.PredictStorageKey;
import com.google.android.gms.internal.identity.C1538n;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.plugins.firebase.analytics.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.j;
import p192m2.k;
import p192m2.l;
import p227o5.C3129f;
import p256q2.d;
import p258q4.f;
import p274r4.g;
import p369x4.e;

/* JADX INFO: compiled from: DefaultEmarsysComponent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ì\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u0091\u00042\u00020\u0001:\u0002\u0091\u0004B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010u\u001a\u00020v2\u0006\u0010\u0002\u001a\u00020\u0003J,\u0010\u0088\u0004\u001a\u0011\u0012\u0005\u0012\u00030Û\u0001\u0012\u0005\u0012\u00030Î\u00010Ì\u00012\b\u0010\u009d\u0001\u001a\u00030\u009e\u00012\b\u0010\u0089\u0004\u001a\u00030Ç\u0001H\u0002J\n\u0010\u008a\u0004\u001a\u00030\u008b\u0004H\u0002J\u001f\u0010\u008c\u0004\u001a\u0018\u0012\u0013\u0012\u0011\u0012\u0005\u0012\u00030Û\u0001\u0012\u0005\u0012\u00030Û\u00010\u008e\u00040\u008d\u0004H\u0002J\u0012\u0010\u008f\u0004\u001a\u00020v2\u0007\u0010\u0090\u0004\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0014\u0010)\u001a\u00020*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u0014\u0010/\u001a\u000200X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0014\u00103\u001a\u000200X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0014\u0010\u0002\u001a\u000205X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0014\u00108\u001a\u000209X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0014\u0010<\u001a\u000209X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u0014\u0010>\u001a\u00020?X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0014\u0010B\u001a\u00020?X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010AR\u0014\u0010D\u001a\u00020EX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020EX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010GR\u0014\u0010J\u001a\u00020KX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0014\u0010N\u001a\u00020KX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010MR\u0014\u0010P\u001a\u00020QX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020QX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bU\u0010SR\u001b\u0010V\u001a\u00020W8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bX\u0010YR\u001b\u0010\\\u001a\u00020]8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\b^\u0010_R\u001b\u0010a\u001a\u00020b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\be\u0010[\u001a\u0004\bc\u0010dR\u001b\u0010f\u001a\u00020g8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bj\u0010[\u001a\u0004\bh\u0010iR\u001b\u0010k\u001a\u00020l8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bo\u0010[\u001a\u0004\bm\u0010nR\u001b\u0010p\u001a\u00020q8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bt\u0010[\u001a\u0004\br\u0010sR\u001b\u0010w\u001a\u00020x8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b{\u0010[\u001a\u0004\by\u0010zR\u0016\u0010|\u001a\n ~*\u0004\u0018\u00010}0}X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u007f\u001a\u00020}8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010[\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0083\u0001\u001a\u00020}8VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010[\u001a\u0006\b\u0084\u0001\u0010\u0081\u0001R)\u0010\u0086\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010[\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R)\u0010\u008c\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008e\u0001\u0010[\u001a\u0006\b\u008d\u0001\u0010\u008a\u0001R)\u0010\u008f\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0091\u0001\u0010[\u001a\u0006\b\u0090\u0001\u0010\u008a\u0001R)\u0010\u0092\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010[\u001a\u0006\b\u0093\u0001\u0010\u008a\u0001R \u0010\u0095\u0001\u001a\u00030\u0096\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0099\u0001\u0010[\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R)\u0010\u009a\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u009c\u0001\u0010[\u001a\u0006\b\u009b\u0001\u0010\u008a\u0001R \u0010\u009d\u0001\u001a\u00030\u009e\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¡\u0001\u0010[\u001a\u0006\b\u009f\u0001\u0010 \u0001R \u0010¢\u0001\u001a\u00030£\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¦\u0001\u0010[\u001a\u0006\b¤\u0001\u0010¥\u0001R \u0010§\u0001\u001a\u00030¨\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b«\u0001\u0010[\u001a\u0006\b©\u0001\u0010ª\u0001R \u0010¬\u0001\u001a\u00030\u00ad\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b°\u0001\u0010[\u001a\u0006\b®\u0001\u0010¯\u0001R \u0010±\u0001\u001a\u00030²\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010[\u001a\u0006\b³\u0001\u0010´\u0001R)\u0010¶\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¸\u0001\u0010[\u001a\u0006\b·\u0001\u0010\u008a\u0001R)\u0010¹\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b»\u0001\u0010[\u001a\u0006\bº\u0001\u0010\u008a\u0001R \u0010¼\u0001\u001a\u00030½\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÀ\u0001\u0010[\u001a\u0006\b¾\u0001\u0010¿\u0001R \u0010Á\u0001\u001a\u00030Â\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÅ\u0001\u0010[\u001a\u0006\bÃ\u0001\u0010Ä\u0001R \u0010Æ\u0001\u001a\u00030Ç\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÊ\u0001\u0010[\u001a\u0006\bÈ\u0001\u0010É\u0001R.\u0010Ë\u0001\u001a\u0011\u0012\u0005\u0012\u00030Í\u0001\u0012\u0005\u0012\u00030Î\u00010Ì\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÑ\u0001\u0010[\u001a\u0006\bÏ\u0001\u0010Ð\u0001R.\u0010Ò\u0001\u001a\u0011\u0012\u0005\u0012\u00030Ó\u0001\u0012\u0005\u0012\u00030Î\u00010Ì\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÕ\u0001\u0010[\u001a\u0006\bÔ\u0001\u0010Ð\u0001R.\u0010Ö\u0001\u001a\u0011\u0012\u0005\u0012\u00030×\u0001\u0012\u0005\u0012\u00030Î\u00010Ì\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÙ\u0001\u0010[\u001a\u0006\bØ\u0001\u0010Ð\u0001R.\u0010Ú\u0001\u001a\u0011\u0012\u0005\u0012\u00030Û\u0001\u0012\u0005\u0012\u00030Î\u00010Ì\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÝ\u0001\u0010[\u001a\u0006\bÜ\u0001\u0010Ð\u0001R \u0010Þ\u0001\u001a\u00030ß\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bâ\u0001\u0010[\u001a\u0006\bà\u0001\u0010á\u0001R \u0010ã\u0001\u001a\u00030ä\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bç\u0001\u0010[\u001a\u0006\bå\u0001\u0010æ\u0001R)\u0010è\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bê\u0001\u0010[\u001a\u0006\bé\u0001\u0010\u008a\u0001R)\u0010ë\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bí\u0001\u0010[\u001a\u0006\bì\u0001\u0010\u008a\u0001R)\u0010î\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bð\u0001\u0010[\u001a\u0006\bï\u0001\u0010\u008a\u0001R)\u0010ñ\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bó\u0001\u0010[\u001a\u0006\bò\u0001\u0010\u008a\u0001R)\u0010ô\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bö\u0001\u0010[\u001a\u0006\bõ\u0001\u0010\u008a\u0001R(\u0010÷\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bù\u0001\u0010[\u001a\u0006\bø\u0001\u0010\u008a\u0001R \u0010ú\u0001\u001a\u00030û\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bþ\u0001\u0010[\u001a\u0006\bü\u0001\u0010ý\u0001R \u0010ÿ\u0001\u001a\u00030û\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0081\u0002\u0010[\u001a\u0006\b\u0080\u0002\u0010ý\u0001R \u0010\u0082\u0002\u001a\u00030û\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0002\u0010[\u001a\u0006\b\u0083\u0002\u0010ý\u0001R \u0010\u0085\u0002\u001a\u00030û\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0002\u0010[\u001a\u0006\b\u0086\u0002\u0010ý\u0001R \u0010\u0088\u0002\u001a\u00030\u0089\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u008c\u0002\u0010[\u001a\u0006\b\u008a\u0002\u0010\u008b\u0002R \u0010\u008d\u0002\u001a\u00030\u008e\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0091\u0002\u0010[\u001a\u0006\b\u008f\u0002\u0010\u0090\u0002R \u0010\u0092\u0002\u001a\u00030\u0093\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0096\u0002\u0010[\u001a\u0006\b\u0094\u0002\u0010\u0095\u0002R \u0010\u0097\u0002\u001a\u00030\u0098\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u009b\u0002\u0010[\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R \u0010\u009c\u0002\u001a\u00030\u009d\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b \u0002\u0010[\u001a\u0006\b\u009e\u0002\u0010\u009f\u0002R \u0010¡\u0002\u001a\u00030¢\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¥\u0002\u0010[\u001a\u0006\b£\u0002\u0010¤\u0002R \u0010¦\u0002\u001a\u00030§\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bª\u0002\u0010[\u001a\u0006\b¨\u0002\u0010©\u0002R \u0010«\u0002\u001a\u00030§\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u00ad\u0002\u0010[\u001a\u0006\b¬\u0002\u0010©\u0002R \u0010®\u0002\u001a\u00030¯\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b²\u0002\u0010[\u001a\u0006\b°\u0002\u0010±\u0002R \u0010³\u0002\u001a\u00030´\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b·\u0002\u0010[\u001a\u0006\bµ\u0002\u0010¶\u0002R \u0010¸\u0002\u001a\u00030´\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bº\u0002\u0010[\u001a\u0006\b¹\u0002\u0010¶\u0002R \u0010»\u0002\u001a\u00030¼\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¿\u0002\u0010[\u001a\u0006\b½\u0002\u0010¾\u0002R \u0010À\u0002\u001a\u00030Á\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÄ\u0002\u0010[\u001a\u0006\bÂ\u0002\u0010Ã\u0002R \u0010Å\u0002\u001a\u00030¢\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÇ\u0002\u0010[\u001a\u0006\bÆ\u0002\u0010¤\u0002R \u0010È\u0002\u001a\u00030É\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÌ\u0002\u0010[\u001a\u0006\bÊ\u0002\u0010Ë\u0002R \u0010Í\u0002\u001a\u00030É\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÏ\u0002\u0010[\u001a\u0006\bÎ\u0002\u0010Ë\u0002R \u0010Ð\u0002\u001a\u00030Ñ\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÔ\u0002\u0010[\u001a\u0006\bÒ\u0002\u0010Ó\u0002R \u0010Õ\u0002\u001a\u00030Ñ\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b×\u0002\u0010[\u001a\u0006\bÖ\u0002\u0010Ó\u0002R \u0010Ø\u0002\u001a\u00030Ù\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÜ\u0002\u0010[\u001a\u0006\bÚ\u0002\u0010Û\u0002R \u0010Ý\u0002\u001a\u00030Ù\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bß\u0002\u0010[\u001a\u0006\bÞ\u0002\u0010Û\u0002R \u0010à\u0002\u001a\u00030á\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bä\u0002\u0010[\u001a\u0006\bâ\u0002\u0010ã\u0002R \u0010å\u0002\u001a\u00030æ\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bé\u0002\u0010[\u001a\u0006\bç\u0002\u0010è\u0002R \u0010ê\u0002\u001a\u00030æ\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bì\u0002\u0010[\u001a\u0006\bë\u0002\u0010è\u0002R \u0010í\u0002\u001a\u00030î\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bñ\u0002\u0010[\u001a\u0006\bï\u0002\u0010ð\u0002R \u0010ò\u0002\u001a\u00030ó\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bö\u0002\u0010[\u001a\u0006\bô\u0002\u0010õ\u0002R \u0010÷\u0002\u001a\u00030ø\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bû\u0002\u0010[\u001a\u0006\bù\u0002\u0010ú\u0002R \u0010ü\u0002\u001a\u00030ý\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0080\u0003\u0010[\u001a\u0006\bþ\u0002\u0010ÿ\u0002R#\u0010\u0081\u0003\u001a\u000e\u0012\u0004\u0012\u00020v0\u0082\u0003j\u0003`\u0083\u0003X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u0084\u0003\u0010\u0085\u0003RW\u0010\u0086\u0003\u001aB\u0012\u0019\u0012\u0017\u0018\u00010\u0088\u0001¢\u0006\u000f\b\u0088\u0003\u0012\n\b\u0089\u0003\u0012\u0005\b\b(\u008a\u0003\u0012\u0017\u0012\u00150\u008b\u0003¢\u0006\u000f\b\u0088\u0003\u0012\n\b\u0089\u0003\u0012\u0005\b\b(\u008c\u0003\u0012\u0004\u0012\u00020v0\u0087\u0003j\u0003`\u008d\u0003X\u0096\u0004¢\u0006\n\n\u0000\u001a\u0006\b\u008e\u0003\u0010\u008f\u0003R)\u0010\u0090\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0092\u0003\u0010[\u001a\u0006\b\u0091\u0003\u0010\u008a\u0001R)\u0010\u0093\u0003\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0095\u0003\u0010[\u001a\u0006\b\u0094\u0003\u0010\u008a\u0001R \u0010\u0096\u0003\u001a\u00030\u0097\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u009a\u0003\u0010[\u001a\u0006\b\u0098\u0003\u0010\u0099\u0003R \u0010\u009b\u0003\u001a\u00030´\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u009d\u0003\u0010[\u001a\u0006\b\u009c\u0003\u0010¶\u0002R \u0010\u009e\u0003\u001a\u00030\u009f\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¢\u0003\u0010[\u001a\u0006\b \u0003\u0010¡\u0003R \u0010£\u0003\u001a\u00030\u009f\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¥\u0003\u0010[\u001a\u0006\b¤\u0003\u0010¡\u0003R \u0010¦\u0003\u001a\u00030´\u00028VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¨\u0003\u0010[\u001a\u0006\b§\u0003\u0010¶\u0002R \u0010©\u0003\u001a\u00030ª\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u00ad\u0003\u0010[\u001a\u0006\b«\u0003\u0010¬\u0003R \u0010®\u0003\u001a\u00030¯\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b²\u0003\u0010[\u001a\u0006\b°\u0003\u0010±\u0003R \u0010³\u0003\u001a\u00030¯\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0003\u0010[\u001a\u0006\b´\u0003\u0010±\u0003R \u0010¶\u0003\u001a\u00030·\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bº\u0003\u0010[\u001a\u0006\b¸\u0003\u0010¹\u0003R \u0010»\u0003\u001a\u00030¼\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¿\u0003\u0010[\u001a\u0006\b½\u0003\u0010¾\u0003R \u0010À\u0003\u001a\u00030Á\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÄ\u0003\u0010[\u001a\u0006\bÂ\u0003\u0010Ã\u0003R \u0010Å\u0003\u001a\u00030Æ\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÉ\u0003\u0010[\u001a\u0006\bÇ\u0003\u0010È\u0003R \u0010Ê\u0003\u001a\u00030Ë\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÎ\u0003\u0010[\u001a\u0006\bÌ\u0003\u0010Í\u0003R \u0010Ï\u0003\u001a\u00030Ð\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÓ\u0003\u0010[\u001a\u0006\bÑ\u0003\u0010Ò\u0003R \u0010Ô\u0003\u001a\u00030Õ\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bØ\u0003\u0010[\u001a\u0006\bÖ\u0003\u0010×\u0003R \u0010Ù\u0003\u001a\u00030Ú\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÝ\u0003\u0010[\u001a\u0006\bÛ\u0003\u0010Ü\u0003R \u0010Þ\u0003\u001a\u00030ß\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bâ\u0003\u0010[\u001a\u0006\bà\u0003\u0010á\u0003R \u0010ã\u0003\u001a\u00030ä\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bç\u0003\u0010[\u001a\u0006\bå\u0003\u0010æ\u0003R \u0010è\u0003\u001a\u00030é\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bì\u0003\u0010[\u001a\u0006\bê\u0003\u0010ë\u0003R \u0010í\u0003\u001a\u00030î\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bñ\u0003\u0010[\u001a\u0006\bï\u0003\u0010ð\u0003R \u0010ò\u0003\u001a\u00030ó\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bö\u0003\u0010[\u001a\u0006\bô\u0003\u0010õ\u0003R \u0010÷\u0003\u001a\u00030ó\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bù\u0003\u0010[\u001a\u0006\bø\u0003\u0010õ\u0003R \u0010ú\u0003\u001a\u00030ä\u00038VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bü\u0003\u0010[\u001a\u0006\bû\u0003\u0010æ\u0003R \u0010ý\u0003\u001a\u00030û\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\bÿ\u0003\u0010[\u001a\u0006\bþ\u0003\u0010ý\u0001R)\u0010\u0080\u0004\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0088\u00010\u0087\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0004\u0010[\u001a\u0006\b\u0081\u0004\u0010\u008a\u0001R \u0010\u0083\u0004\u001a\u00030\u0084\u00048VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0004\u0010[\u001a\u0006\b\u0085\u0004\u0010\u0086\u0004¨\u0006\u0092\u0004"}, d2 = {"Lcom/emarsys/di/DefaultEmarsysComponent;", "Lcom/emarsys/di/EmarsysComponent;", "config", "Lcom/emarsys/config/EmarsysConfig;", "<init>", "(Lcom/emarsys/config/EmarsysConfig;)V", "isHuaweiServiceAvailable", "", "isGoogleAvailable", "isGooglePlayServiceAvailable", "()Z", "notificationOpenedActivityClass", "Ljava/lang/Class;", "getNotificationOpenedActivityClass", "()Ljava/lang/Class;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "deepLink", "Lcom/emarsys/deeplink/DeepLinkApi;", "getDeepLink", "()Lcom/emarsys/deeplink/DeepLinkApi;", "messageInbox", "Lcom/emarsys/inbox/MessageInboxApi;", "getMessageInbox", "()Lcom/emarsys/inbox/MessageInboxApi;", "loggingMessageInbox", "getLoggingMessageInbox", "inApp", "Lcom/emarsys/inapp/InAppApi;", "getInApp", "()Lcom/emarsys/inapp/InAppApi;", "loggingInApp", "getLoggingInApp", "onEventAction", "Lcom/emarsys/oneventaction/OnEventActionApi;", "getOnEventAction", "()Lcom/emarsys/oneventaction/OnEventActionApi;", "loggingOnEventAction", "getLoggingOnEventAction", "push", "Lcom/emarsys/push/PushApi;", "getPush", "()Lcom/emarsys/push/PushApi;", "loggingPush", "getLoggingPush", "predict", "Lcom/emarsys/predict/PredictApi;", "getPredict", "()Lcom/emarsys/predict/PredictApi;", "loggingPredict", "getLoggingPredict", "Lcom/emarsys/config/ConfigApi;", "getConfig", "()Lcom/emarsys/config/ConfigApi;", "geofence", "Lcom/emarsys/geofence/GeofenceApi;", "getGeofence", "()Lcom/emarsys/geofence/GeofenceApi;", "loggingGeofence", "getLoggingGeofence", "mobileEngage", "Lcom/emarsys/mobileengage/MobileEngageApi;", "getMobileEngage", "()Lcom/emarsys/mobileengage/MobileEngageApi;", "loggingMobileEngage", "getLoggingMobileEngage", "predictRestricted", "Lcom/emarsys/predict/PredictRestrictedApi;", "getPredictRestricted", "()Lcom/emarsys/predict/PredictRestrictedApi;", "loggingPredictRestricted", "getLoggingPredictRestricted", "clientService", "Lcom/emarsys/clientservice/ClientServiceApi;", "getClientService", "()Lcom/emarsys/clientservice/ClientServiceApi;", "loggingClientService", "getLoggingClientService", "eventService", "Lcom/emarsys/eventservice/EventServiceApi;", "getEventService", "()Lcom/emarsys/eventservice/EventServiceApi;", "loggingEventService", "getLoggingEventService", "responseHandlersProcessor", "Lcom/emarsys/core/response/ResponseHandlersProcessor;", "getResponseHandlersProcessor", "()Lcom/emarsys/core/response/ResponseHandlersProcessor;", "responseHandlersProcessor$delegate", "Lkotlin/Lazy;", "clipboardManager", "Landroid/content/ClipboardManager;", "getClipboardManager", "()Landroid/content/ClipboardManager;", "clipboardManager$delegate", "transitionSafeCurrentActivityWatchdog", "Lcom/emarsys/core/activity/TransitionSafeCurrentActivityWatchdog;", "getTransitionSafeCurrentActivityWatchdog", "()Lcom/emarsys/core/activity/TransitionSafeCurrentActivityWatchdog;", "transitionSafeCurrentActivityWatchdog$delegate", "overlayInAppPresenter", "Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;", "getOverlayInAppPresenter", "()Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;", "overlayInAppPresenter$delegate", "activityLifecycleActionRegistry", "Lcom/emarsys/core/activity/ActivityLifecycleActionRegistry;", "getActivityLifecycleActionRegistry", "()Lcom/emarsys/core/activity/ActivityLifecycleActionRegistry;", "activityLifecycleActionRegistry$delegate", "activityLifecycleWatchdog", "Lcom/emarsys/core/activity/ActivityLifecycleWatchdog;", "getActivityLifecycleWatchdog", "()Lcom/emarsys/core/activity/ActivityLifecycleWatchdog;", "activityLifecycleWatchdog$delegate", "initializeResponseHandlers", "", "restClient", "Lcom/emarsys/core/request/RestClient;", "getRestClient", "()Lcom/emarsys/core/request/RestClient;", "restClient$delegate", "oldSharedPrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "sharedPreferences", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences$delegate", "sharedPreferencesV3", "getSharedPreferencesV3", "sharedPreferencesV3$delegate", "contactTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "getContactTokenStorage", "()Lcom/emarsys/core/storage/Storage;", "contactTokenStorage$delegate", "clientStateStorage", "getClientStateStorage", "clientStateStorage$delegate", "pushTokenStorage", "getPushTokenStorage", "pushTokenStorage$delegate", "localPushTokenStorage", "getLocalPushTokenStorage", "localPushTokenStorage$delegate", "uuidProvider", "Lcom/emarsys/core/provider/uuid/UUIDProvider;", "getUuidProvider", "()Lcom/emarsys/core/provider/uuid/UUIDProvider;", "uuidProvider$delegate", "clientIdStorage", "getClientIdStorage", "clientIdStorage$delegate", "coreDbHelper", "Lcom/emarsys/core/database/helper/CoreDbHelper;", "getCoreDbHelper", "()Lcom/emarsys/core/database/helper/CoreDbHelper;", "coreDbHelper$delegate", "crypto", "Lcom/emarsys/core/crypto/Crypto;", "getCrypto", "()Lcom/emarsys/core/crypto/Crypto;", "crypto$delegate", "clientIdProvider", "Lcom/emarsys/core/provider/clientid/ClientIdProvider;", "getClientIdProvider", "()Lcom/emarsys/core/provider/clientid/ClientIdProvider;", "clientIdProvider$delegate", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "getDeviceInfo", "()Lcom/emarsys/core/device/DeviceInfo;", "deviceInfo$delegate", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "getTimestampProvider", "()Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "timestampProvider$delegate", "refreshTokenStorage", "getRefreshTokenStorage", "refreshTokenStorage$delegate", "contactFieldValueStorage", "getContactFieldValueStorage", "contactFieldValueStorage$delegate", "sessionIdHolder", "Lcom/emarsys/mobileengage/session/SessionIdHolder;", "getSessionIdHolder", "()Lcom/emarsys/mobileengage/session/SessionIdHolder;", "sessionIdHolder$delegate", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "requestContext$delegate", "inAppEventHandlerInternal", "Lcom/emarsys/mobileengage/iam/InAppEventHandlerInternal;", "getInAppEventHandlerInternal", "()Lcom/emarsys/mobileengage/iam/InAppEventHandlerInternal;", "inAppEventHandlerInternal$delegate", "shardRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/shard/ShardModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "getShardRepository", "()Lcom/emarsys/core/database/repository/Repository;", "shardRepository$delegate", "buttonClickedRepository", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "getButtonClickedRepository", "buttonClickedRepository$delegate", "displayedIamRepository", "Lcom/emarsys/mobileengage/iam/model/displayediam/DisplayedIam;", "getDisplayedIamRepository", "displayedIamRepository$delegate", "requestModelRepository", "Lcom/emarsys/core/request/model/RequestModel;", "getRequestModelRepository", "requestModelRepository$delegate", "connectionWatchdog", "Lcom/emarsys/core/connection/ConnectionWatchDog;", "getConnectionWatchdog", "()Lcom/emarsys/core/connection/ConnectionWatchDog;", "connectionWatchdog$delegate", "coreCompletionHandler", "Lcom/emarsys/core/DefaultCoreCompletionHandler;", "getCoreCompletionHandler", "()Lcom/emarsys/core/DefaultCoreCompletionHandler;", "coreCompletionHandler$delegate", "clientServiceStorage", "getClientServiceStorage", "clientServiceStorage$delegate", "eventServiceStorage", "getEventServiceStorage", "eventServiceStorage$delegate", "deepLinkServiceStorage", "getDeepLinkServiceStorage", "deepLinkServiceStorage$delegate", "messageInboxServiceStorage", "getMessageInboxServiceStorage", "messageInboxServiceStorage$delegate", "deviceEventStateStorage", "getDeviceEventStateStorage", "deviceEventStateStorage$delegate", "geofenceInitialEnterTriggerEnabledStorage", "getGeofenceInitialEnterTriggerEnabledStorage", "geofenceInitialEnterTriggerEnabledStorage$delegate", "clientServiceEndpointProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "getClientServiceEndpointProvider", "()Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "clientServiceEndpointProvider$delegate", "eventServiceEndpointProvider", "getEventServiceEndpointProvider", "eventServiceEndpointProvider$delegate", "deepLinkServiceProvider", "getDeepLinkServiceProvider", "deepLinkServiceProvider$delegate", "messageInboxServiceProvider", "getMessageInboxServiceProvider", "messageInboxServiceProvider$delegate", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "getRequestModelHelper", "()Lcom/emarsys/mobileengage/util/RequestModelHelper;", "requestModelHelper$delegate", "coreCompletionHandlerRefreshTokenProxyProvider", "Lcom/emarsys/request/CoreCompletionHandlerRefreshTokenProxyProvider;", "getCoreCompletionHandlerRefreshTokenProxyProvider", "()Lcom/emarsys/request/CoreCompletionHandlerRefreshTokenProxyProvider;", "coreCompletionHandlerRefreshTokenProxyProvider$delegate", "worker", "Lcom/emarsys/core/worker/Worker;", "getWorker", "()Lcom/emarsys/core/worker/Worker;", "worker$delegate", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "getRequestManager", "()Lcom/emarsys/core/request/RequestManager;", "requestManager$delegate", "mobileEngageRequestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "getMobileEngageRequestModelFactory", "()Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "mobileEngageRequestModelFactory$delegate", "loggingMobileEngageInternal", "Lcom/emarsys/mobileengage/MobileEngageInternal;", "getLoggingMobileEngageInternal", "()Lcom/emarsys/mobileengage/MobileEngageInternal;", "loggingMobileEngageInternal$delegate", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "getEventServiceInternal", "()Lcom/emarsys/mobileengage/event/EventServiceInternal;", "eventServiceInternal$delegate", "loggingEventServiceInternal", "getLoggingEventServiceInternal", "loggingEventServiceInternal$delegate", "mobileEngageSession", "Lcom/emarsys/mobileengage/session/MobileEngageSession;", "getMobileEngageSession", "()Lcom/emarsys/mobileengage/session/MobileEngageSession;", "mobileEngageSession$delegate", "notificationCacheableEventHandler", "Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "getNotificationCacheableEventHandler", "()Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "notificationCacheableEventHandler$delegate", "silentMessageCacheableEventHandler", "getSilentMessageCacheableEventHandler", "silentMessageCacheableEventHandler$delegate", "notificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;", "getNotificationInformationListenerProvider", "()Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;", "notificationInformationListenerProvider$delegate", "silentNotificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/SilentNotificationInformationListenerProvider;", "getSilentNotificationInformationListenerProvider", "()Lcom/emarsys/mobileengage/push/SilentNotificationInformationListenerProvider;", "silentNotificationInformationListenerProvider$delegate", "mobileEngageInternal", "getMobileEngageInternal", "mobileEngageInternal$delegate", "clientServiceInternal", "Lcom/emarsys/mobileengage/client/ClientServiceInternal;", "getClientServiceInternal", "()Lcom/emarsys/mobileengage/client/ClientServiceInternal;", "clientServiceInternal$delegate", "loggingClientServiceInternal", "getLoggingClientServiceInternal", "loggingClientServiceInternal$delegate", "messageInboxInternal", "Lcom/emarsys/mobileengage/inbox/MessageInboxInternal;", "getMessageInboxInternal", "()Lcom/emarsys/mobileengage/inbox/MessageInboxInternal;", "messageInboxInternal$delegate", "loggingMessageInboxInternal", "getLoggingMessageInboxInternal", "loggingMessageInboxInternal$delegate", "inAppInternal", "Lcom/emarsys/mobileengage/iam/InAppInternal;", "getInAppInternal", "()Lcom/emarsys/mobileengage/iam/InAppInternal;", "inAppInternal$delegate", "loggingInAppInternal", "getLoggingInAppInternal", "loggingInAppInternal$delegate", "deepLinkInternal", "Lcom/emarsys/mobileengage/deeplink/DeepLinkInternal;", "getDeepLinkInternal", "()Lcom/emarsys/mobileengage/deeplink/DeepLinkInternal;", "deepLinkInternal$delegate", "pushInternal", "Lcom/emarsys/mobileengage/push/PushInternal;", "getPushInternal", "()Lcom/emarsys/mobileengage/push/PushInternal;", "pushInternal$delegate", "loggingPushInternal", "getLoggingPushInternal", "loggingPushInternal$delegate", "webViewFactory", "Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;", "getWebViewFactory", "()Lcom/emarsys/mobileengage/iam/webview/IamWebViewFactory;", "webViewFactory$delegate", "currentActivityProvider", "Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "getCurrentActivityProvider", "()Lcom/emarsys/core/provider/activity/CurrentActivityProvider;", "currentActivityProvider$delegate", "iamJsBridgeFactory", "Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridgeFactory;", "getIamJsBridgeFactory", "()Lcom/emarsys/mobileengage/iam/jsbridge/IamJsBridgeFactory;", "iamJsBridgeFactory$delegate", "jsCommandFactoryProvider", "Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactoryProvider;", "getJsCommandFactoryProvider", "()Lcom/emarsys/mobileengage/iam/jsbridge/JSCommandFactoryProvider;", "jsCommandFactoryProvider$delegate", "jsOnCloseListener", "Lkotlin/Function0;", "Lcom/emarsys/mobileengage/iam/jsbridge/OnCloseListener;", "getJsOnCloseListener", "()Lkotlin/jvm/functions/Function0;", "jsOnAppEventListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "property", "Lorg/json/JSONObject;", "json", "Lcom/emarsys/mobileengage/iam/jsbridge/OnAppEventListener;", "getJsOnAppEventListener", "()Lkotlin/jvm/functions/Function2;", "deviceInfoPayloadStorage", "getDeviceInfoPayloadStorage", "deviceInfoPayloadStorage$delegate", "logLevelStorage", "getLogLevelStorage", "logLevelStorage$delegate", "pushTokenProvider", "Lcom/emarsys/mobileengage/push/PushTokenProvider;", "getPushTokenProvider", "()Lcom/emarsys/mobileengage/push/PushTokenProvider;", "pushTokenProvider$delegate", "onEventActionCacheableEventHandler", "getOnEventActionCacheableEventHandler", "onEventActionCacheableEventHandler$delegate", "notificationActionCommandFactory", "Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "getNotificationActionCommandFactory", "()Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "notificationActionCommandFactory$delegate", "silentMessageActionCommandFactory", "getSilentMessageActionCommandFactory", "silentMessageActionCommandFactory$delegate", "geofenceCacheableEventHandler", "getGeofenceCacheableEventHandler", "geofenceCacheableEventHandler$delegate", "fusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "getFusedLocationProviderClient", "()Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationProviderClient$delegate", "geofenceInternal", "Lcom/emarsys/mobileengage/geofence/GeofenceInternal;", "getGeofenceInternal", "()Lcom/emarsys/mobileengage/geofence/GeofenceInternal;", "geofenceInternal$delegate", "loggingGeofenceInternal", "getLoggingGeofenceInternal", "loggingGeofenceInternal$delegate", "contactTokenResponseHandler", "Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;", "getContactTokenResponseHandler", "()Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;", "contactTokenResponseHandler$delegate", "remoteMessageMapperFactory", "Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperFactory;", "getRemoteMessageMapperFactory", "()Lcom/emarsys/mobileengage/service/mapper/RemoteMessageMapperFactory;", "remoteMessageMapperFactory$delegate", "fileDownloader", "Lcom/emarsys/core/util/FileDownloader;", "getFileDownloader", "()Lcom/emarsys/core/util/FileDownloader;", "fileDownloader$delegate", "appLifecycleObserver", "Lcom/emarsys/core/app/AppLifecycleObserver;", "getAppLifecycleObserver", "()Lcom/emarsys/core/app/AppLifecycleObserver;", "appLifecycleObserver$delegate", "keyValueStore", "Lcom/emarsys/core/storage/KeyValueStore;", "getKeyValueStore", "()Lcom/emarsys/core/storage/KeyValueStore;", "keyValueStore$delegate", "predictRequestContext", "Lcom/emarsys/predict/request/PredictRequestContext;", "getPredictRequestContext", "()Lcom/emarsys/predict/request/PredictRequestContext;", "predictRequestContext$delegate", "configInternal", "Lcom/emarsys/config/ConfigInternal;", "getConfigInternal", "()Lcom/emarsys/config/ConfigInternal;", "configInternal$delegate", "remoteConfigForegroundRefresher", "Lcom/emarsys/config/RemoteConfigForegroundRefresher;", "getRemoteConfigForegroundRefresher", "()Lcom/emarsys/config/RemoteConfigForegroundRefresher;", "remoteConfigForegroundRefresher$delegate", "coreSQLiteDatabase", "Lcom/emarsys/core/database/CoreSQLiteDatabase;", "getCoreSQLiteDatabase", "()Lcom/emarsys/core/database/CoreSQLiteDatabase;", "coreSQLiteDatabase$delegate", "logShardTrigger", "Ljava/lang/Runnable;", "getLogShardTrigger", "()Ljava/lang/Runnable;", "logShardTrigger$delegate", "logger", "Lcom/emarsys/core/util/log/Logger;", "getLogger", "()Lcom/emarsys/core/util/log/Logger;", "logger$delegate", "predictRequestModelBuilderProvider", "Lcom/emarsys/predict/provider/PredictRequestModelBuilderProvider;", "getPredictRequestModelBuilderProvider", "()Lcom/emarsys/predict/provider/PredictRequestModelBuilderProvider;", "predictRequestModelBuilderProvider$delegate", "predictInternal", "Lcom/emarsys/predict/PredictInternal;", "getPredictInternal", "()Lcom/emarsys/predict/PredictInternal;", "predictInternal$delegate", "loggingPredictInternal", "getLoggingPredictInternal", "loggingPredictInternal$delegate", "predictShardTrigger", "getPredictShardTrigger", "predictShardTrigger$delegate", "predictServiceProvider", "getPredictServiceProvider", "predictServiceProvider$delegate", "predictServiceStorage", "getPredictServiceStorage", "predictServiceStorage$delegate", "predictMultiIdRequestModelFactory", "Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;", "getPredictMultiIdRequestModelFactory", "()Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;", "predictMultiIdRequestModelFactory$delegate", "createRequestModelRepository", "inAppEventHandler", "createPublicKey", "Ljava/security/PublicKey;", "createRequestModelMappers", "", "Lcom/emarsys/core/Mapper;", "logInitialSetup", "emarsysConfig", "Companion", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class j implements l {

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final /* synthetic */ int f33243x1 = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @NotNull
    public final b f33244A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33245A0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @NotNull
    public final b f33246B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33247B0;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33248C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33249C0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33250D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33251D0;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33252E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33253E0;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33254F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33255F0;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33256G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33257G0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33258H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33259H0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33260I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33261I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final SharedPreferences f33262J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33263J0;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33264K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33265K0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33266L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33267L0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33268M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33269M0;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33270N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33271N0;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33272O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33273O0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33274P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33275P0;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33276Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33277Q0;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33278R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33279R0;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33280S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33281S0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33282T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    @NotNull
    public final b f33283T0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33284U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    @NotNull
    public final h f33285U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33286V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33287V0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33288W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33289W0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33290X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33291X0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33292Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33293Y0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33294Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33295Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33296a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33297a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33298b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33299b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33300c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33301c1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33302d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33303d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33304e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33305e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33306e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final J2.a f33307f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33308f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33309f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p179l3.b f33310g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33311g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33312g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final c f33313h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33314h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33315h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final c f33316i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33317i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33318i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final J3.b f33319j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33320j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33321j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final J3.b f33322k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33323k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33324k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final p354w4.b f33325l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33326l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33327l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final p354w4.b f33328m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33329m0;

    @NotNull
    public final SynchronizedLazyImpl m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final G4.b f33330n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33331n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33332n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final G4.b f33333o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33334o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33335o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final e f33336p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33337p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33338p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final e f33339q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33340q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33341q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final p192m2.b f33342r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33343r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33344r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final I3.b f33345s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33346s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33347s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final I3.b f33348t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33349t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33350t1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final i f33351u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33352u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33353u1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final i f33354v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33355v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33356v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final p369x4.i f33357w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33358w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33359w1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    public final p369x4.i f33360x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33361x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final p178l2.b f33362y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33363y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    public final p178l2.b f33364z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33365z0;

    /* JADX INFO: compiled from: DefaultEmarsysComponent.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/emarsys/di/DefaultEmarsysComponent$Companion;", "", "<init>", "()V", "EMARSYS_SHARED_PREFERENCES_NAME", "", "EMARSYS_SECURE_SHARED_PREFERENCES_NAME", "EMARSYS_SECURE_SHARED_PREFERENCES_V3_NAME", "GEOFENCE_LIMIT", "", "PUBLIC_KEY", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v255, types: [m3.b] */
    public j(@NotNull final k config) {
        boolean zBooleanValue;
        final int i10 = 9;
        final int i11 = 10;
        final int i12 = 1;
        boolean z10 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        Object[] objArr12 = 0;
        Object[] objArr13 = 0;
        Object[] objArr14 = 0;
        Object[] objArr15 = 0;
        Intrinsics.checkNotNullParameter(config, "config");
        DefaultConstructorMarker defaultConstructorMarker = null;
        try {
            Class<?> cls = Class.forName("k2.i", true, config.f33201a.getClassLoader());
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            Class[] clsArr = (Class[]) C2979o.c(Context.class).toArray(new Class[0]);
            Method declaredMethod = cls.getDeclaredMethod("check", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(objNewInstance, config.f33201a.getApplicationContext());
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        this.f33304e = (C3129f.f33903b.c(config.f33201a, C3129f.f33902a) == 0) == zBooleanValue || !zBooleanValue;
        p336v2.a.f36623a.getClass();
        HandlerThread handlerThread = new HandlerThread("CoreSDKHandlerThread-" + UUID.randomUUID());
        handlerThread.start();
        HandlerThread handlerThread2 = new HandlerThread("NetworkHandlerThread-" + UUID.randomUUID());
        handlerThread2.start();
        HandlerThread handlerThread3 = new HandlerThread("NetworkHandlerThread-" + UUID.randomUUID());
        handlerThread3.start();
        J2.a aVar = new J2.a(new J2.b(new p336v2.b(handlerThread)), new J2.b(new p336v2.b(handlerThread2)), new J2.b(new p336v2.b(handlerThread3)));
        this.f33307f = aVar;
        Object objNewProxyInstance = Proxy.newProxyInstance(p179l3.a.class.getClassLoader(), p179l3.a.class.getInterfaces(), new d(new p179l3.a(false, 1, null)));
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.deeplink.DeepLinkApi");
        }
        p179l3.b bVar = (p179l3.b) objNewProxyInstance;
        Object objNewProxyInstance2 = Proxy.newProxyInstance(bVar.getClass().getClassLoader(), bVar.getClass().getInterfaces(), new p256q2.b(bVar, aVar, 5L));
        if (objNewProxyInstance2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.deeplink.DeepLinkApi");
        }
        this.f33310g = (p179l3.b) objNewProxyInstance2;
        Object objNewProxyInstance3 = Proxy.newProxyInstance(L3.b.class.getClassLoader(), L3.b.class.getInterfaces(), new d(new L3.b(false, 1, null)));
        if (objNewProxyInstance3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inbox.MessageInboxApi");
        }
        c cVar = (c) objNewProxyInstance3;
        Object objNewProxyInstance4 = Proxy.newProxyInstance(cVar.getClass().getClassLoader(), cVar.getClass().getInterfaces(), new p256q2.b(cVar, aVar, 5L));
        if (objNewProxyInstance4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inbox.MessageInboxApi");
        }
        this.f33313h = (c) objNewProxyInstance4;
        Object objNewProxyInstance5 = Proxy.newProxyInstance(L3.b.class.getClassLoader(), L3.b.class.getInterfaces(), new d(new L3.b(true)));
        if (objNewProxyInstance5 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inbox.MessageInboxApi");
        }
        c cVar2 = (c) objNewProxyInstance5;
        Object objNewProxyInstance6 = Proxy.newProxyInstance(cVar2.getClass().getClassLoader(), cVar2.getClass().getInterfaces(), new p256q2.b(cVar2, aVar, 5L));
        if (objNewProxyInstance6 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inbox.MessageInboxApi");
        }
        this.f33316i = (c) objNewProxyInstance6;
        Object objNewProxyInstance7 = Proxy.newProxyInstance(J3.a.class.getClassLoader(), J3.a.class.getInterfaces(), new d(new J3.a(z10, i12, defaultConstructorMarker)));
        if (objNewProxyInstance7 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inapp.InAppApi");
        }
        J3.b bVar2 = (J3.b) objNewProxyInstance7;
        Object objNewProxyInstance8 = Proxy.newProxyInstance(bVar2.getClass().getClassLoader(), bVar2.getClass().getInterfaces(), new p256q2.b(bVar2, aVar, 5L));
        if (objNewProxyInstance8 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inapp.InAppApi");
        }
        this.f33319j = (J3.b) objNewProxyInstance8;
        Object objNewProxyInstance9 = Proxy.newProxyInstance(J3.a.class.getClassLoader(), J3.a.class.getInterfaces(), new d(new J3.a(true)));
        if (objNewProxyInstance9 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inapp.InAppApi");
        }
        J3.b bVar3 = (J3.b) objNewProxyInstance9;
        Object objNewProxyInstance10 = Proxy.newProxyInstance(bVar3.getClass().getClassLoader(), bVar3.getClass().getInterfaces(), new p256q2.b(bVar3, aVar, 5L));
        if (objNewProxyInstance10 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.inapp.InAppApi");
        }
        this.f33322k = (J3.b) objNewProxyInstance10;
        Object objNewProxyInstance11 = Proxy.newProxyInstance(p354w4.a.class.getClassLoader(), p354w4.a.class.getInterfaces(), new d(new p354w4.a()));
        if (objNewProxyInstance11 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.oneventaction.OnEventActionApi");
        }
        p354w4.b bVar4 = (p354w4.b) objNewProxyInstance11;
        Object objNewProxyInstance12 = Proxy.newProxyInstance(bVar4.getClass().getClassLoader(), bVar4.getClass().getInterfaces(), new p256q2.b(bVar4, aVar, 5L));
        if (objNewProxyInstance12 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.oneventaction.OnEventActionApi");
        }
        this.f33325l = (p354w4.b) objNewProxyInstance12;
        Object objNewProxyInstance13 = Proxy.newProxyInstance(p354w4.a.class.getClassLoader(), p354w4.a.class.getInterfaces(), new d(new p354w4.a()));
        if (objNewProxyInstance13 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.oneventaction.OnEventActionApi");
        }
        p354w4.b bVar5 = (p354w4.b) objNewProxyInstance13;
        Object objNewProxyInstance14 = Proxy.newProxyInstance(bVar5.getClass().getClassLoader(), bVar5.getClass().getInterfaces(), new p256q2.b(bVar5, aVar, 5L));
        if (objNewProxyInstance14 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.oneventaction.OnEventActionApi");
        }
        this.f33328m = (p354w4.b) objNewProxyInstance14;
        Object objNewProxyInstance15 = Proxy.newProxyInstance(G4.a.class.getClassLoader(), G4.a.class.getInterfaces(), new d(new G4.a(objArr15 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance15 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.push.PushApi");
        }
        G4.b bVar6 = (G4.b) objNewProxyInstance15;
        Object objNewProxyInstance16 = Proxy.newProxyInstance(bVar6.getClass().getClassLoader(), bVar6.getClass().getInterfaces(), new p256q2.b(bVar6, aVar, 5L));
        if (objNewProxyInstance16 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.push.PushApi");
        }
        this.f33330n = (G4.b) objNewProxyInstance16;
        Object objNewProxyInstance17 = Proxy.newProxyInstance(G4.a.class.getClassLoader(), G4.a.class.getInterfaces(), new d(new G4.a(true)));
        if (objNewProxyInstance17 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.push.PushApi");
        }
        G4.b bVar7 = (G4.b) objNewProxyInstance17;
        Object objNewProxyInstance18 = Proxy.newProxyInstance(bVar7.getClass().getClassLoader(), bVar7.getClass().getInterfaces(), new p256q2.b(bVar7, aVar, 5L));
        if (objNewProxyInstance18 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.push.PushApi");
        }
        this.f33333o = (G4.b) objNewProxyInstance18;
        Object objNewProxyInstance19 = Proxy.newProxyInstance(p369x4.d.class.getClassLoader(), p369x4.d.class.getInterfaces(), new d(new p369x4.d(objArr14 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance19 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictApi");
        }
        e eVar = (e) objNewProxyInstance19;
        Object objNewProxyInstance20 = Proxy.newProxyInstance(eVar.getClass().getClassLoader(), eVar.getClass().getInterfaces(), new p256q2.b(eVar, aVar, 5L));
        if (objNewProxyInstance20 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictApi");
        }
        this.f33336p = (e) objNewProxyInstance20;
        Object objNewProxyInstance21 = Proxy.newProxyInstance(p369x4.d.class.getClassLoader(), p369x4.d.class.getInterfaces(), new d(new p369x4.d(true)));
        if (objNewProxyInstance21 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictApi");
        }
        e eVar2 = (e) objNewProxyInstance21;
        Object objNewProxyInstance22 = Proxy.newProxyInstance(eVar2.getClass().getClassLoader(), eVar2.getClass().getInterfaces(), new p256q2.b(eVar2, aVar, 5L));
        if (objNewProxyInstance22 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictApi");
        }
        this.f33339q = (e) objNewProxyInstance22;
        Object objNewProxyInstance23 = Proxy.newProxyInstance(p192m2.a.class.getClassLoader(), p192m2.a.class.getInterfaces(), new d(new p192m2.a()));
        if (objNewProxyInstance23 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.config.ConfigApi");
        }
        p192m2.b bVar8 = (p192m2.b) objNewProxyInstance23;
        Object objNewProxyInstance24 = Proxy.newProxyInstance(bVar8.getClass().getClassLoader(), bVar8.getClass().getInterfaces(), new p256q2.b(bVar8, aVar, 5L));
        if (objNewProxyInstance24 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.config.ConfigApi");
        }
        this.f33342r = (p192m2.b) objNewProxyInstance24;
        Object objNewProxyInstance25 = Proxy.newProxyInstance(I3.a.class.getClassLoader(), I3.a.class.getInterfaces(), new d(new I3.a(objArr13 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance25 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.geofence.GeofenceApi");
        }
        I3.b bVar9 = (I3.b) objNewProxyInstance25;
        Object objNewProxyInstance26 = Proxy.newProxyInstance(bVar9.getClass().getClassLoader(), bVar9.getClass().getInterfaces(), new p256q2.b(bVar9, aVar, 5L));
        if (objNewProxyInstance26 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.geofence.GeofenceApi");
        }
        this.f33345s = (I3.b) objNewProxyInstance26;
        Object objNewProxyInstance27 = Proxy.newProxyInstance(I3.a.class.getClassLoader(), I3.a.class.getInterfaces(), new d(new I3.a(true)));
        if (objNewProxyInstance27 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.geofence.GeofenceApi");
        }
        I3.b bVar10 = (I3.b) objNewProxyInstance27;
        Object objNewProxyInstance28 = Proxy.newProxyInstance(bVar10.getClass().getClassLoader(), bVar10.getClass().getInterfaces(), new p256q2.b(bVar10, aVar, 5L));
        if (objNewProxyInstance28 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.geofence.GeofenceApi");
        }
        this.f33348t = (I3.b) objNewProxyInstance28;
        Object objNewProxyInstance29 = Proxy.newProxyInstance(h.class.getClassLoader(), h.class.getInterfaces(), new d(new h(objArr12 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance29 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
        }
        i iVar = (i) objNewProxyInstance29;
        Object objNewProxyInstance30 = Proxy.newProxyInstance(iVar.getClass().getClassLoader(), iVar.getClass().getInterfaces(), new p256q2.b(iVar, aVar, 5L));
        if (objNewProxyInstance30 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
        }
        this.f33351u = (i) objNewProxyInstance30;
        Object objNewProxyInstance31 = Proxy.newProxyInstance(h.class.getClassLoader(), h.class.getInterfaces(), new d(new h(true)));
        if (objNewProxyInstance31 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
        }
        i iVar2 = (i) objNewProxyInstance31;
        Object objNewProxyInstance32 = Proxy.newProxyInstance(iVar2.getClass().getClassLoader(), iVar2.getClass().getInterfaces(), new p256q2.b(iVar2, aVar, 5L));
        if (objNewProxyInstance32 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
        }
        this.f33354v = (i) objNewProxyInstance32;
        Object objNewProxyInstance33 = Proxy.newProxyInstance(p369x4.h.class.getClassLoader(), p369x4.h.class.getInterfaces(), new d(new p369x4.h(objArr11 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance33 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
        }
        p369x4.i iVar3 = (p369x4.i) objNewProxyInstance33;
        Object objNewProxyInstance34 = Proxy.newProxyInstance(iVar3.getClass().getClassLoader(), iVar3.getClass().getInterfaces(), new p256q2.b(iVar3, aVar, 5L));
        if (objNewProxyInstance34 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
        }
        this.f33357w = (p369x4.i) objNewProxyInstance34;
        Object objNewProxyInstance35 = Proxy.newProxyInstance(p369x4.h.class.getClassLoader(), p369x4.h.class.getInterfaces(), new d(new p369x4.h(true)));
        if (objNewProxyInstance35 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
        }
        p369x4.i iVar4 = (p369x4.i) objNewProxyInstance35;
        Object objNewProxyInstance36 = Proxy.newProxyInstance(iVar4.getClass().getClassLoader(), iVar4.getClass().getInterfaces(), new p256q2.b(iVar4, aVar, 5L));
        if (objNewProxyInstance36 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.predict.PredictRestrictedApi");
        }
        this.f33360x = (p369x4.i) objNewProxyInstance36;
        Object objNewProxyInstance37 = Proxy.newProxyInstance(p178l2.a.class.getClassLoader(), p178l2.a.class.getInterfaces(), new d(new p178l2.a(objArr10 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance37 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.clientservice.ClientServiceApi");
        }
        p178l2.b bVar11 = (p178l2.b) objNewProxyInstance37;
        Object objNewProxyInstance38 = Proxy.newProxyInstance(bVar11.getClass().getClassLoader(), bVar11.getClass().getInterfaces(), new p256q2.b(bVar11, aVar, 5L));
        if (objNewProxyInstance38 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.clientservice.ClientServiceApi");
        }
        this.f33362y = (p178l2.b) objNewProxyInstance38;
        Object objNewProxyInstance39 = Proxy.newProxyInstance(p178l2.a.class.getClassLoader(), p178l2.a.class.getInterfaces(), new d(new p178l2.a(true)));
        if (objNewProxyInstance39 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.clientservice.ClientServiceApi");
        }
        p178l2.b bVar12 = (p178l2.b) objNewProxyInstance39;
        Object objNewProxyInstance40 = Proxy.newProxyInstance(bVar12.getClass().getClassLoader(), bVar12.getClass().getInterfaces(), new p256q2.b(bVar12, aVar, 5L));
        if (objNewProxyInstance40 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.clientservice.ClientServiceApi");
        }
        this.f33364z = (p178l2.b) objNewProxyInstance40;
        Object objNewProxyInstance41 = Proxy.newProxyInstance(H3.a.class.getClassLoader(), H3.a.class.getInterfaces(), new d(new H3.a(objArr9 == true ? 1 : 0, i12, defaultConstructorMarker)));
        if (objNewProxyInstance41 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.eventservice.EventServiceApi");
        }
        b bVar13 = (b) objNewProxyInstance41;
        Object objNewProxyInstance42 = Proxy.newProxyInstance(bVar13.getClass().getClassLoader(), bVar13.getClass().getInterfaces(), new p256q2.b(bVar13, aVar, 5L));
        if (objNewProxyInstance42 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.eventservice.EventServiceApi");
        }
        this.f33244A = (b) objNewProxyInstance42;
        Object objNewProxyInstance43 = Proxy.newProxyInstance(H3.a.class.getClassLoader(), H3.a.class.getInterfaces(), new d(new H3.a(true)));
        if (objNewProxyInstance43 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.eventservice.EventServiceApi");
        }
        b bVar14 = (b) objNewProxyInstance43;
        Object objNewProxyInstance44 = Proxy.newProxyInstance(bVar14.getClass().getClassLoader(), bVar14.getClass().getInterfaces(), new p256q2.b(bVar14, aVar, 5L));
        if (objNewProxyInstance44 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.eventservice.EventServiceApi");
        }
        this.f33246B = (b) objNewProxyInstance44;
        this.f33248C = m.b(new Je.j(i10));
        final Object[] objArr16 = objArr8 == true ? 1 : 0;
        this.f33250D = m.b(new Function0() { // from class: m3.a
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                k kVar = config;
                switch (objArr16) {
                    case 0:
                        int i13 = j.f33243x1;
                        Application application = kVar.f33201a;
                        Intrinsics.d(application, "null cannot be cast to non-null type android.content.Context");
                        Object objB = r0.a.b.b(application, ClipboardManager.class);
                        Intrinsics.d(objB, "null cannot be cast to non-null type android.content.ClipboardManager");
                        return (ClipboardManager) objB;
                    default:
                        int i14 = j.f33243x1;
                        Application application2 = kVar.f33201a;
                        p243p5.a<p5.a.d.c> aVar2 = N5.i.f5034a;
                        C1538n c1538n = new C1538n(application2);
                        Intrinsics.checkNotNullExpressionValue(c1538n, "getFusedLocationProviderClient(...)");
                        return c1538n;
                }
            }
        });
        final int i13 = 2;
        this.f33252E = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i13) {
                    case 0:
                        int i14 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i15 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i16 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i17 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i18 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i19 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i20 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i21 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i22 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i23 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i24 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i25 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i26 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i27 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i29 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i14 = 6;
        this.f33254F = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i14) {
                    case 0:
                        int i15 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i16 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i17 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i18 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i19 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i110 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i20 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i21 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i22 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i23 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i24 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i25 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i26 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i27 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i29 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33256G = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i11) {
                    case 0:
                        int i15 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i16 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i17 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i18 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i19 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i110 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i20 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i21 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i22 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i23 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i24 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i25 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i26 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i27 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i29 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i15 = 12;
        this.f33258H = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i15) {
                    case 0:
                        int i16 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i17 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i18 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i19 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i110 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i111 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i20 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i21 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i22 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i23 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i24 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i25 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i26 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i27 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i29 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i16 = 15;
        this.f33260I = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i16) {
                    case 0:
                        int i17 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i18 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i19 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i111 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i112 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i20 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i21 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i22 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i23 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i24 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i25 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i26 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i27 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i29 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33262J = config.f33201a.getSharedPreferences("emarsys_shared_preferences", 0);
        this.f33264K = m.b(new g(config, this, 2));
        this.f33266L = m.b(new g(config, this, 3));
        final int i17 = 16;
        this.f33268M = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i17) {
                    case 0:
                        int i18 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i19 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i20 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i21 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i22 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i23 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i24 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i25 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i26 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i27 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i28 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33270N = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i12) {
                    case 0:
                        int i18 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i19 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i112 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i113 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i20 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i21 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i22 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i23 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i24 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i25 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i26 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i27 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i29 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i18 = 4;
        this.f33272O = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i18) {
                    case 0:
                        int i19 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i20 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i21 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i22 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i23 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i24 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i25 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i26 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i27 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i28 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i29 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i19 = 8;
        this.f33274P = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i19) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i20 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i21 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i22 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i23 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i24 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i25 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i26 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i27 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i28 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        final int i20 = 12;
        this.f33276Q = m.b(new Je.l(i20));
        this.f33278R = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i20) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i21 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i22 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i23 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i24 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i25 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i26 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i27 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i28 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i29 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i210 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final Object[] objArr17 = objArr7 == true ? 1 : 0;
        this.f33280S = m.b(new Function0() { // from class: m3.i
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                k kVar = config;
                switch (objArr17) {
                    case 0:
                        int i21 = j.f33243x1;
                        return new B2.b(kVar.f33201a, new LinkedHashMap());
                    default:
                        int i22 = j.f33243x1;
                        return new p051d3.e(kVar.f33201a);
                }
            }
        });
        final int i21 = 17;
        this.f33282T = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i21) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i22 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i23 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i24 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i25 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i26 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i27 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i28 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i29 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i210 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i211 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33284U = m.b(new f(this, config, 3));
        int i22 = 5;
        this.f33286V = m.b(new d(config, this, i22));
        this.f33288W = m.b(new Je.k(i22));
        final Object[] objArr18 = objArr6 == true ? 1 : 0;
        this.f33290X = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (objArr18) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i23 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i24 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i25 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i26 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i27 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i28 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i210 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i211 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        final Object[] objArr19 = objArr5 == true ? 1 : 0;
        this.f33292Y = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (objArr19) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i23 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i24 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i25 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i26 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i27 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i28 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i29 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i210 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i211 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i212 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        this.f33294Z = m.b(new Je.l(i11));
        this.f33296a0 = m.b(new d(config, this, objArr4 == true ? 1 : 0));
        this.f33298b0 = m.b(new Je.k(6));
        final Object[] objArr20 = objArr3 == true ? 1 : 0;
        this.f33300c0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (objArr20) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i23 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i24 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i25 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i26 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i27 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i28 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i29 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i210 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i212 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33302d0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i12) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i23 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i24 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i25 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i26 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i27 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i28 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i210 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i211 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33305e0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i12) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i23 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i24 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i25 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i26 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i27 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i28 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i29 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i210 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i211 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i212 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i23 = 2;
        this.f33308f0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i23) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i24 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i25 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i26 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i27 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i28 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i29 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i211 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i212 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33311g0 = m.b(new f(config, this, (int) (objArr2 == true ? 1 : 0)));
        this.f33314h0 = m.b(new Je.j(i11));
        final int i24 = 2;
        this.f33317i0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i24) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i25 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i26 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i27 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i29 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i210 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i211 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i212 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i213 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i214 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i25 = 3;
        this.f33320j0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i25) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i26 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i27 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i28 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i29 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i210 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i211 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i212 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i213 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i214 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i215 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33323k0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i25) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i26 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i27 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i28 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i29 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i210 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i211 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i213 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i214 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i215 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33326l0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i25) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i26 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i27 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i210 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i211 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i212 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i213 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i214 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i215 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i26 = 4;
        this.f33329m0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i26) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i27 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i28 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i29 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i210 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i211 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i212 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i213 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i214 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i215 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i216 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33331n0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i26) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i27 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i28 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i29 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i210 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i211 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i212 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i214 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i215 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        final int i27 = 5;
        this.f33334o0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i27) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i28 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i29 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i210 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i211 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i212 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i213 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i214 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i215 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i217 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33337p0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i27) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i28 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i210 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i211 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i212 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i213 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i214 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i215 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i216 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i217 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33340q0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i27) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i28 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i29 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i210 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i212 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i213 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i214 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i215 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i216 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i217 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i28 = 6;
        this.f33343r0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i28) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i29 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i210 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i211 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i212 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i214 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i215 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i216 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i217 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33346s0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i28) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i29 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i215 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i216 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i217 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i218 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i29 = 7;
        this.f33349t0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i29) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i30 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i31 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i32 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33352u0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i29) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i30 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i31 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i32 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i33 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33355v0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i29) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i30 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i31 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i32 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i33 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i30 = 8;
        this.f33358w0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i30) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i31 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i32 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i33 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33361x0 = m.b(new Je.k(i29));
        this.f33363y0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i10) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i31 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i32 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i33 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33365z0 = m.b(new Je.j(11));
        final int i31 = 8;
        this.f33245A0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i31) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i32 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i33 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i34 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i35 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i36 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        this.f33247B0 = m.b(new Je.j(12));
        this.f33249C0 = m.b(new Je.k(i31));
        this.f33251D0 = m.b(new Je.l(11));
        this.f33253E0 = m.b(new Je.j(13));
        this.f33255F0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i10) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i32 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i33 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i34 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i35 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i36 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        this.f33257G0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i10) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i32 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i33 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i34 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i35 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i36 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33259H0 = m.b(new Je.k(i10));
        final int i32 = 11;
        this.f33261I0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i32) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i33 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i34 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i35 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33263J0 = m.b(new Je.j(14));
        this.f33265K0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i11) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i33 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i35 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i36 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i37 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        this.f33267L0 = m.b(new Je.j(15));
        final int i33 = 11;
        this.f33269M0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i33) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i34 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i35 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i36 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i37 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i38 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        this.f33271N0 = m.b(new g(config, this));
        this.f33273O0 = m.b(new Je.j(16));
        final int i34 = 13;
        this.f33275P0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i34) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i35 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i36 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i37 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33277Q0 = m.b(new Je.j(17));
        this.f33279R0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i34) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i35 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i36 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i37 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i38 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i39 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i35 = 14;
        this.f33281S0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i35) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i36 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i37 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i38 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33283T0 = new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i11) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i36 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i37 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i38 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i39 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i310 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        };
        this.f33285U0 = new h(this, objArr == true ? 1 : 0);
        final int i36 = 11;
        this.f33287V0 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i36) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i37 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i38 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i39 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i310 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i311 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        final int i37 = 14;
        this.f33289W0 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i37) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i38 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i39 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i310 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i311 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i312 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i38 = 16;
        this.f33291X0 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i38) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i39 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i310 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i311 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33293Y0 = m.b(new Je.k(i11));
        this.f33295Z0 = m.b(new g(config, this, i12));
        this.f33297a1 = m.b(new d(config, this, i12));
        this.f33299b1 = m.b(new Je.k(11));
        this.f33301c1 = m.b(new Function0() { // from class: m3.a
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                k kVar = config;
                switch (i12) {
                    case 0:
                        int i110 = j.f33243x1;
                        Application application = kVar.f33201a;
                        Intrinsics.d(application, "null cannot be cast to non-null type android.content.Context");
                        Object objB = r0.a.b.b(application, ClipboardManager.class);
                        Intrinsics.d(objB, "null cannot be cast to non-null type android.content.ClipboardManager");
                        return (ClipboardManager) objB;
                    default:
                        int i111 = j.f33243x1;
                        Application application2 = kVar.f33201a;
                        p243p5.a<p5.a.d.c> aVar2 = N5.i.f5034a;
                        C1538n c1538n = new C1538n(application2);
                        Intrinsics.checkNotNullExpressionValue(c1538n, "getFusedLocationProviderClient(...)");
                        return c1538n;
                }
            }
        });
        this.f33303d1 = m.b(new d(config, this, 2));
        final int i39 = 12;
        this.f33306e1 = m.b(new Je.k(i39));
        this.f33309f1 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i39) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i310 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i311 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i312 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i313 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33312g1 = m.b(new f(config, this, i12));
        this.f33315h1 = m.b(new Function0() { // from class: m3.i
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                k kVar = config;
                switch (i12) {
                    case 0:
                        int i210 = j.f33243x1;
                        return new B2.b(kVar.f33201a, new LinkedHashMap());
                    default:
                        int i211 = j.f33243x1;
                        return new p051d3.e(kVar.f33201a);
                }
            }
        });
        final int i40 = 15;
        this.f33318i1 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i40) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i310 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i311 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i312 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i313 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i41 = 18;
        this.f33321j1 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i41) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i310 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i311 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i312 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        this.f33324k1 = m.b(new d(config, this, 3));
        final int i42 = 16;
        this.f33327l1 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i42) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i310 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i311 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i312 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i313 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i43 = 19;
        this.m1 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i43) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i310 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i311 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i312 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i44 = 13;
        this.f33332n1 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i44) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i310 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i311 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i312 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i313 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33335o1 = m.b(new f(this, config, 2));
        this.f33338p1 = m.b(new d(config, this));
        final int i45 = 20;
        this.f33341q1 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i45) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i310 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i311 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i312 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i46 = 14;
        this.f33344r1 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i46) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i310 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i311 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i312 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i313 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        this.f33347s1 = m.b(new Je.k(13));
        final int i47 = 21;
        this.f33350t1 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i47) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i310 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i311 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i312 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
        final int i48 = 15;
        this.f33353u1 = m.b(new Function0(this) { // from class: m3.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33225b;

            {
                this.f33225b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33225b;
                switch (i48) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.REFRESH_TOKEN, jVar.J());
                    case 1:
                        int i111 = j.f33243x1;
                        return new p099g4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i210 = j.f33243x1;
                        B2.b bVarF = jVar.f();
                        return new p131i4.a(new W2.c(bVarF, jVar.f33307f), (C2.c) jVar.f33305e0.getValue(), (C2.c) jVar.f33302d0.getValue(), jVar.M(), jVar.O(), (p020b4.d) jVar.f33298b0.getValue(), (H2.b) jVar.f33337p0.getValue(), jVar.I());
                    case 3:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEEPLINK_SERVICE_URL, jVar.J());
                    case 4:
                        int i212 = j.f33243x1;
                        return new BooleanStorage(MobileEngageStorageKey.GEOFENCE_INITIAL_ENTER_TRIGGER, jVar.J());
                    case 5:
                        int i213 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33320j0.getValue(), "https://mobile-events.eservice.emarsys.net");
                    case 6:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33326l0.getValue(), "https://me-inbox.eservice.emarsys.net/v3");
                    case 7:
                        int i215 = j.f33243x1;
                        return new p162k3.b((C2.c) jVar.f33308f0.getValue(), (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f, (p224o2.b) jVar.f33314h0.getValue(), (U2.e) jVar.f33260I.getValue(), (H4.b) jVar.f33349t0.getValue());
                    case 8:
                        int i216 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.LOCAL_PUSH_TOKEN, jVar.J());
                    case 9:
                        int i217 = j.f33243x1;
                        return new T3.b(jVar.H(), jVar.z());
                    case 10:
                        int i218 = j.f33243x1;
                        Activity activityA = jVar.h().a();
                        if (activityA instanceof ActivityC1473j) {
                            jVar.f33307f.b(new p163k4.b((ActivityC1473j) activityA, 3));
                        }
                        return Unit.f31176a;
                    case 11:
                        int i219 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_INFO_HASH, jVar.J());
                    case 12:
                        int i310 = j.f33243x1;
                        return new g("contactToken", jVar.e(), jVar.I());
                    case 13:
                        int i311 = j.f33243x1;
                        return jVar.f().b();
                    case 14:
                        int i312 = j.f33243x1;
                        return new p369x4.a(jVar.D(), jVar.H(), (C4.b) jVar.f33359w1.getValue(), jVar.f33307f, (B4.a) jVar.f33341q1.getValue(), new p369x4.g(), null, 64, null);
                    case 15:
                        int i313 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33356v1.getValue(), "https://recommender.scarabresearch.com/merchants");
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_TOKEN, jVar.J());
                }
            }
        });
        final int i49 = 17;
        this.f33356v1 = m.b(new Function0(this) { // from class: m3.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33227b;

            {
                this.f33227b = this;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() {
                j jVar = this.f33227b;
                switch (i49) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CONTACT_FIELD_VALUE, jVar.J());
                    case 1:
                        int i210 = j.f33243x1;
                        return new p115h4.b(jVar.f(), jVar.f33307f);
                    case 2:
                        int i211 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_SERVICE_URL, jVar.J());
                    case 3:
                        int i212 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.MESSAGE_INBOX_SERVICE_URL, jVar.J());
                    case 4:
                        int i213 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.PUSH_TOKEN, jVar.J());
                    case 5:
                        int i214 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33323k0.getValue(), "https://deep-link.eservice.emarsys.net");
                    case 6:
                        int i215 = j.f33243x1;
                        return new p338v4.a((H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (H2.b) jVar.f33353u1.getValue());
                    case 7:
                        a aVar2 = jVar.f33307f;
                        C2.c cVar3 = (C2.c) jVar.f33308f0.getValue();
                        C2.c cVar4 = (C2.c) jVar.f33300c0.getValue();
                        p162k3.e eVar3 = (p162k3.e) jVar.f33352u0.getValue();
                        U2.e eVar4 = (U2.e) jVar.f33260I.getValue();
                        SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33314h0;
                        return new U2.b(aVar2, cVar3, cVar4, eVar3, eVar4, (p224o2.b) synchronizedLazyImpl.getValue(), (p224o2.b) synchronizedLazyImpl.getValue(), (H4.b) jVar.f33349t0.getValue(), new p162k3.d());
                    case 8:
                        int i216 = j.f33243x1;
                        return new p322u4.a(jVar.M(), jVar.O(), jVar.k(), (p322u4.b) jVar.f33294Z.getValue(), jVar.e(), jVar.G());
                    case 9:
                        int i217 = j.f33243x1;
                        return new N3.f(jVar.H(), jVar.z(), jVar.G(), (p322u4.a) jVar.f33245A0.getValue(), (p322u4.b) jVar.f33294Z.getValue());
                    case 10:
                        int i218 = j.f33243x1;
                        return new p020b4.b((p020b4.d) jVar.f33298b0.getValue(), jVar.k());
                    case 11:
                        int i219 = j.f33243x1;
                        return new U3.c(jVar.G(), (H2.b) jVar.f33340q0.getValue(), jVar.H());
                    case 12:
                        int i310 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.HARDWARE_ID, jVar.J());
                    case 13:
                        return new p068e4.d(jVar.f33307f);
                    case 14:
                        int i311 = j.f33243x1;
                        return new com.emarsys.core.storage.k(CoreStorageKey.LOG_LEVEL, jVar.J());
                    case 15:
                        int i312 = j.f33243x1;
                        return new p320u2.a((p322u4.a) jVar.f33245A0.getValue(), jVar.f33307f);
                    case 16:
                        int i313 = j.f33243x1;
                        p161k2.d dVar = new p161k2.d(jVar.G());
                        return new j(jVar.G(), jVar.y(), jVar.E(), jVar.D(), jVar.i(), jVar.H(), dVar, new p192m2.m(new P2.a(), (O2.a) jVar.f33284U.getValue()), (com.emarsys.core.storage.i) jVar.f33317i0.getValue(), (com.emarsys.core.storage.i) jVar.f33320j0.getValue(), (com.emarsys.core.storage.i) jVar.f33323k0.getValue(), (com.emarsys.core.storage.i) jVar.f33356v1.getValue(), (com.emarsys.core.storage.i) jVar.f33326l0.getValue(), jVar.p(), (p399z2.b) jVar.f33282T.getValue(), jVar.b(), jVar.f33307f, jVar.C(), (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i314 = j.f33243x1;
                        return new com.emarsys.core.storage.k(PredictStorageKey.PREDICT_SERVICE_URL, jVar.J());
                }
            }
        });
        final int i50 = 22;
        this.f33359w1 = m.b(new Function0(this) { // from class: m3.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f33232b;

            {
                this.f33232b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p174kotlin.jvm.functions.Function0
            public final Object invoke() throws InvalidKeySpecException {
                j jVar = this.f33232b;
                switch (i50) {
                    case 0:
                        int i110 = j.f33243x1;
                        return new p019b3.b(jVar.f(), jVar.f33307f);
                    case 1:
                        int i111 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.CLIENT_STATE, jVar.J());
                    case 2:
                        return new p240p2.b(jVar.f33307f.f3391a, jVar.h());
                    case 3:
                        int i112 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.EVENT_SERVICE_URL, jVar.J());
                    case 4:
                        int i113 = j.f33243x1;
                        return new com.emarsys.core.storage.k(MobileEngageStorageKey.DEVICE_EVENT_STATE, jVar.J());
                    case 5:
                        int i114 = j.f33243x1;
                        return new H2.b((com.emarsys.core.storage.i) jVar.f33317i0.getValue(), "https://me-client.eservice.emarsys.net");
                    case 6:
                        a aVar2 = jVar.f33307f;
                        return new p020b4.i(aVar2, new p036c4.b(aVar2, jVar.M(), jVar.n(), (C2.c) jVar.f33305e0.getValue(), jVar.P()), jVar.M(), jVar.N());
                    case 7:
                        int i115 = j.f33243x1;
                        return new H4.b(new V2.b((C2.c) jVar.f33308f0.getValue(), jVar.f33307f), (U2.e) jVar.f33260I.getValue(), jVar.e(), (com.emarsys.core.storage.i) jVar.f33290X.getValue(), (com.emarsys.core.storage.i) jVar.f33272O.getValue(), (p224o2.b) jVar.f33314h0.getValue(), jVar.I(), (g) jVar.f33309f1.getValue(), jVar.z(), (C4.b) jVar.f33359w1.getValue());
                    case 8:
                        int i210 = j.f33243x1;
                        return new p242p4.a(jVar.G(), (H2.b) jVar.f33334o0.getValue(), (H2.b) jVar.f33337p0.getValue(), (H2.b) jVar.f33343r0.getValue(), (C2.c) jVar.f33302d0.getValue());
                    case 9:
                        int i211 = j.f33243x1;
                        return new Y3.b(jVar.z(), jVar.H());
                    case 10:
                        int i212 = j.f33243x1;
                        return new ActivityLifecycleActionRegistry(jVar.f33307f, jVar.h(), p.i(new V3.a(jVar.b(), jVar.j(), jVar.i(), null, 0, false, 56, null), new U3.a((U3.b) jVar.f33269M0.getValue(), 0, false, null, 14, null), new Z3.b(jVar.m(), 0, false, null, 14, null), new p020b4.a(jVar.k(), jVar.e(), 0 == true ? 1 : 0, false, null, 28, null)));
                    case 11:
                        return new p180l4.d(jVar.f33307f, jVar.H(), jVar.z(), new p180l4.g());
                    case 12:
                        int i213 = j.f33243x1;
                        return new ActivityLifecycleWatchdog(jVar.a());
                    case 13:
                        return new p163k4.e((p068e4.d) jVar.f33279R0.getValue(), (p068e4.h) jVar.f33281S0.getValue(), jVar.f33307f);
                    case 14:
                        int i214 = j.f33243x1;
                        return new p068e4.h(jVar.h(), jVar.f33307f, jVar.n(), (C2.c) jVar.f33302d0.getValue(), jVar.f33283T0, jVar.f33285U0, jVar.M(), (ClipboardManager) jVar.f33250D.getValue());
                    case 15:
                        int i215 = j.f33243x1;
                        return new U2.e(new p352w2.a(), jVar.M(), (Z2.b) jVar.f33248C.getValue(), p.g(new p258q4.e(jVar.G(), jVar.I()), new f(jVar.G(), jVar.I()), new p258q4.b(jVar.G(), jVar.I()), new M3.a(jVar.G(), jVar.I(), jVar.D()), new p258q4.c(jVar.G()), new p258q4.d(jVar.G(), jVar.I(), (com.emarsys.core.storage.i) jVar.f33329m0.getValue())), jVar.f33307f);
                    case 16:
                        int i216 = j.f33243x1;
                        return new p226o4.c((com.emarsys.core.storage.i) jVar.f33272O.getValue());
                    case 17:
                        int i217 = j.f33243x1;
                        jVar.getClass();
                        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAELjWEUIBX9zlm1OI4gF1hMCBLzpaBwgs9HlmSIBAqP4MDGy4ibOOV3FVDrnAY0Q34LZTbPBlp3gRNZJ19UoSy2Q==", 0)));
                        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
                        return new p399z2.b(publicKeyGeneratePublic);
                    case 18:
                        int i218 = j.f33243x1;
                        return new com.emarsys.core.storage.c(jVar.J());
                    case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                        int i219 = j.f33243x1;
                        p192m2.c cVarD = jVar.d();
                        Intrinsics.d(cVarD, "null cannot be cast to non-null type com.emarsys.config.DefaultConfigInternal");
                        return new l((j) cVarD, (p352w2.b) jVar.f33311g0.getValue(), jVar.f33307f);
                    case 20:
                        int i310 = j.f33243x1;
                        return new B4.a(jVar.D(), new C4.a(jVar.D()), (H2.b) jVar.f33353u1.getValue());
                    case 21:
                        int i311 = j.f33243x1;
                        return new BatchingShardTrigger((C2.c) jVar.f33300c0.getValue(), new p114h3.a(1), new p035c3.b("predict_%"), new p067e3.a(1), new E4.a(jVar.D(), (B4.a) jVar.f33341q1.getValue()), jVar.H(), BatchingShardTrigger.RequestStrategy.PERSISTENT, (p352w2.b) jVar.f33311g0.getValue());
                    default:
                        int i312 = j.f33243x1;
                        return new C4.b(jVar.D(), (H2.b) jVar.f33334o0.getValue());
                }
            }
        });
    }

    @NotNull
    public final p226o4.e A() {
        return (p226o4.e) this.f33251D0.getValue();
    }

    @NotNull
    public final p020b4.i B() {
        return (p020b4.i) this.f33254F.getValue();
    }

    @NotNull
    public final p369x4.f C() {
        return (p369x4.f) this.f33344r1.getValue();
    }

    @NotNull
    public final C4.c D() {
        return (C4.c) this.f33324k1.getValue();
    }

    @NotNull
    public final p226o4.f E() {
        return (p226o4.f) this.f33271N0.getValue();
    }

    @NotNull
    public final p306t4.b F() {
        return (p306t4.b) this.f33312g1.getValue();
    }

    @NotNull
    public final N3.k G() {
        return (N3.k) this.f33296a0.getValue();
    }

    @NotNull
    public final U2.b H() {
        return (U2.b) this.f33355v0.getValue();
    }

    @NotNull
    public final p338v4.a I() {
        return (p338v4.a) this.f33346s0.getValue();
    }

    @NotNull
    public final SharedPreferences J() {
        return (SharedPreferences) this.f33266L.getValue();
    }

    @NotNull
    public final p194m4.a K() {
        return (p194m4.a) this.f33297a1.getValue();
    }

    @NotNull
    public final p226o4.h L() {
        return (p226o4.h) this.f33253E0.getValue();
    }

    @NotNull
    public final Q2.a M() {
        return (Q2.a) this.f33288W.getValue();
    }

    @NotNull
    public final p240p2.b N() {
        return (p240p2.b) this.f33252E.getValue();
    }

    @NotNull
    public final R2.a O() {
        return (R2.a) this.f33276Q.getValue();
    }

    @NotNull
    public final p163k4.e P() {
        return (p163k4.e) this.f33275P0.getValue();
    }

    @NotNull
    public final ActivityLifecycleActionRegistry a() {
        return (ActivityLifecycleActionRegistry) this.f33256G.getValue();
    }

    @NotNull
    public final T3.a b() {
        return (T3.a) this.f33257G0.getValue();
    }

    @NotNull
    public final com.emarsys.core.storage.i<String> c() {
        return (com.emarsys.core.storage.i) this.f33270N.getValue();
    }

    @NotNull
    public final p192m2.c d() {
        return (p192m2.c) this.f33327l1.getValue();
    }

    @NotNull
    public final com.emarsys.core.storage.i<String> e() {
        return (com.emarsys.core.storage.i) this.f33268M.getValue();
    }

    @NotNull
    public final B2.b f() {
        return (B2.b) this.f33280S.getValue();
    }

    @NotNull
    public final A2.a g() {
        return (A2.a) this.f33332n1.getValue();
    }

    @NotNull
    public final N2.a h() {
        return (N2.a) this.f33277Q0.getValue();
    }

    @NotNull
    public final F2.c i() {
        return (F2.c) this.f33286V.getValue();
    }

    @NotNull
    public final com.emarsys.core.storage.i<String> j() {
        return (com.emarsys.core.storage.i) this.f33287V0.getValue();
    }

    @NotNull
    public final Y3.c k() {
        return (Y3.c) this.f33363y0.getValue();
    }

    @NotNull
    public final p051d3.e l() {
        return (p051d3.e) this.f33315h1.getValue();
    }

    @NotNull
    public final Z3.f m() {
        return (Z3.f) this.f33303d1.getValue();
    }

    @NotNull
    public final p020b4.e n() {
        return (p020b4.e) this.f33265K0.getValue();
    }

    @NotNull
    public final com.emarsys.core.storage.i<String> o() {
        return (com.emarsys.core.storage.i) this.f33274P.getValue();
    }

    @NotNull
    public final com.emarsys.core.storage.i<String> p() {
        return (com.emarsys.core.storage.i) this.f33289W0.getValue();
    }

    @NotNull
    public final p083f3.d q() {
        return (p083f3.d) this.f33338p1.getValue();
    }

    @NotNull
    public final Z3.f r() {
        return (Z3.f) this.f33306e1.getValue();
    }

    @NotNull
    public final p020b4.e s() {
        return (p020b4.e) this.f33267L0.getValue();
    }

    @NotNull
    public final p180l4.f t() {
        return (p180l4.f) this.f33263J0.getValue();
    }

    @NotNull
    public final N3.j u() {
        return (N3.j) this.f33361x0.getValue();
    }

    @NotNull
    public final p369x4.f v() {
        return (p369x4.f) this.f33347s1.getValue();
    }

    @NotNull
    public final p226o4.f w() {
        return (p226o4.f) this.f33273O0.getValue();
    }

    @NotNull
    public final p180l4.f x() {
        return (p180l4.f) this.f33261I0.getValue();
    }

    @NotNull
    public final N3.j y() {
        return (N3.j) this.f33255F0.getValue();
    }

    @NotNull
    public final p242p4.a z() {
        return (p242p4.a) this.f33358w0.getValue();
    }
}
